

package com.studentgrade.controller;



import com.studentgrade.bean.User;
import com.studentgrade.dao.CourseEnrollmentDao;
import com.studentgrade.dao.UserDAO;
import com.studentgrade.util.ValidateForm;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.mindrot.jbcrypt.BCrypt;




public class RegisterServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;
	private static final int BCRYPT_WORK_FACTOR = 12;
	private static final String LOGIN = "/app/Login.jsp";
	private static final String REGISTER = "/app/Register.jsp";
	private static final String DASHBOARD_STUDENT = "/student/dashboard-student.jsp";
	private static final String DASHBOARD_TEACHER = "/teacher/dashboard-teacher.jsp";



	@Override

	public void init() throws ServletException {

		super.init();

		try {


			userDAO = new UserDAO();

		} catch (Exception e) {


			throw new ServletException("Failed to initialize UserService: ", e);

		}

	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		RequestDispatcher dispatch = request.getRequestDispatcher(REGISTER);
		dispatch.forward(request, response);
		return;

	}



	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		String fullname = request.getParameter("fullname");
		String email = request.getParameter("email");

		String password = request.getParameter("password");
		String role = request.getParameter("role");

		String phone = request.getParameter("phone");
		String gender = request.getParameter("gender");
		String dept = request.getParameter("department");

		String error = ValidateForm.validationForm(fullname, email, password, role, phone, gender, dept);

		if (error != null) {


			request.setAttribute("error", error);
			request.getRequestDispatcher(REGISTER).forward(request, response);
			return;

		}

		try {


			if (userDAO.existsByEmail(email)) {


				request.setAttribute("error", "Email is already registered. Use a different email.");
				request.getRequestDispatcher(REGISTER).forward(request, response);
				return;

			}

		} catch (Exception e) {


			request.setAttribute("error", "Failed to check email availability. Try again later.");
			request.getRequestDispatcher(REGISTER).forward(request, response);
			return;

		}

		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(BCRYPT_WORK_FACTOR));

		User user = new User();
		user.setFullName(fullname);
		user.setEmail(email);
		user.setPassword(hashedPassword);
		user.setRole(role);

		user.setPhoneNumber(phone);
		user.setGender(gender);
		user.setCreate_at(new Timestamp(System.currentTimeMillis()));
		user.setDepartment(dept);

		try {


			boolean isRegister = userDAO.register(user);

			if (isRegister) {


				int studentId = userDAO.getUserIdByEmail(email);
				user.setUserId(studentId);

				if (role.equalsIgnoreCase("student")) {


					CourseEnrollmentDao enrollmentDAO = new CourseEnrollmentDao();
					enrollmentDAO.autoAssignCoursesToStudent(studentId, dept);

				}

				HttpSession oldSession = request.getSession(false);

				if (oldSession != null) {


					oldSession.invalidate();

				}

				HttpSession session = request.getSession(true);
				session.setAttribute("user", user);
				session.setMaxInactiveInterval(3600);
				String userRole = user.getRole() != null ? user.getRole().toLowerCase() : "";

				if (userRole.equals("student")) {


					response.sendRedirect(request.getContextPath() + DASHBOARD_STUDENT);

				} else if (userRole.equals("teacher")) {


					response.sendRedirect(request.getContextPath() + DASHBOARD_TEACHER);

				} else {


					response.sendRedirect(request.getContextPath() + LOGIN);

				}

				return;

			} else {


				request.setAttribute("error", "Registration failed. Please try again.");
				request.getRequestDispatcher(REGISTER).forward(request, response);
				return;

			}

		} catch (SQLException e) {


			e.printStackTrace();
			request.setAttribute("error", "unable to complete. try again later");
			request.getRequestDispatcher(REGISTER).forward(request, response);
			return;

		}

	}



}
