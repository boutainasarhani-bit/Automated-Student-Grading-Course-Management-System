

package com.studentgrade.controller;



import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import com.studentgrade.bean.TeacherTaskViewBean;
import com.studentgrade.bean.User;
import com.studentgrade.dao.TeacherTaskDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;




public class TaskCompletionServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TeacherTaskDao tachertaskDao;



	@Override
	public void init() throws ServletException {

		// TODO Auto-generated method stub
		super.init();

		try {


			tachertaskDao = new TeacherTaskDao();

		} catch (Exception e) {


			throw new ServletException("failed to initilize taskDao: ", e);

		}

	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
			return;

		}

		User login = (User) session.getAttribute("user");
		int teacherId = login.getUserId();

		int taskId = Integer.parseInt(request.getParameter("taskId"));

		try {


			List<TeacherTaskViewBean> students = tachertaskDao.getStudentsForTask(teacherId, taskId);

			System.out.println("DEBUG: Loaded students = " + students.size());

			request.setAttribute("students", students);
			request.setAttribute("taskId", taskId);

			request.getRequestDispatcher("/teacher/task-completion.jsp").forward(request, response);

		} catch (Exception e) {


			throw new ServletException("Error loading task completion page", e);

		}

	}



	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
			return;

		}

		try {


			int statusId = Integer.parseInt(request.getParameter("statusId"));

			String completionStatus = request.getParameter("completionStatus");

			if (completionStatus == null) {


				completionStatus = "pending";

			}

			String marksStr = request.getParameter("marks");
			BigDecimal marks = null;

			if (marksStr != null && !marksStr.isEmpty()) {


				marks = new BigDecimal(marksStr);

			}

			String feedback = request.getParameter("feedback");

			tachertaskDao.updateStudentMarks(statusId, completionStatus, marks, feedback);

			int taskId = Integer.parseInt(request.getParameter("taskId"));
			response.sendRedirect(request.getContextPath() + "/viewTaskandMark?taskId=" + taskId);

		} catch (Exception e) {


			throw new ServletException("Error updating student marks", e);

		}

	}



}
