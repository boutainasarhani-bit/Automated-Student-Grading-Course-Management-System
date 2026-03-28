package com.studentgrade.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.studentgrade.bean.User;
import com.studentgrade.dao.UserDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;
	private static final String LOGIN = "/app/Login.jsp";
	private static final String DASHBOARD_STUDENT = "/student/dashboard";
	private static final String DASHBOARD_TEACHER = "/teacher-dashboard";
	private static final String DASHBOARD_ADMIN = "/dashboard-admin.jsp";

	private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
		try {
			userDAO = new UserDAO();
		} catch (Exception e) {
			throw new ServletException("failed to initlize userDAO for login: ", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatch = request.getRequestDispatcher(LOGIN);
		dispatch.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		if (email == null || email.trim().isEmpty()) {
			request.setAttribute("error", "email required");
			request.getRequestDispatcher(LOGIN).forward(request, response);
			return;
		}
		if (!email.matches(EMAIL_PATTERN)) {
			request.setAttribute("error", "incorrect email address");
			request.getRequestDispatcher(LOGIN).forward(request, response);
			return;
		}

		if (password == null || password.trim().isEmpty()) {
			request.setAttribute("error", "password required");
			request.getRequestDispatcher(LOGIN).forward(request, response);
			return;

		}

		User user = new User();
		user.setEmail(email);
		user.setPassword(password);
		try {
			User login = userDAO.login(user);
			if (login == null) {
				request.setAttribute("error", "Invalid email or password");
				request.getRequestDispatcher(LOGIN).forward(request, response);
				return;
			}

			String userRole = login.getRole() != null ? login.getRole().toLowerCase() : "";

			request.getSession().setAttribute("user", login);
			if (userRole.equals("student")) {
				response.sendRedirect(request.getContextPath() + DASHBOARD_STUDENT);

			} else if (userRole.equals("teacher")) {
				response.sendRedirect(request.getContextPath() + DASHBOARD_TEACHER);

			}  else if (userRole.equals("admin")) {
				response.sendRedirect(request.getContextPath() + DASHBOARD_ADMIN);

			} else {
				request.setAttribute("error", "Invalid user role");
				request.getRequestDispatcher(LOGIN).forward(request, response);
			}
			return;
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("error", "login failed. try again later");
			request.getRequestDispatcher(LOGIN).forward(request, response);
			return;

		}

	}

}
