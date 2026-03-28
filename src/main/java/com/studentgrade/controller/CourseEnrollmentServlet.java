package com.studentgrade.controller;

// Reuse the inner class from DAO (or extract to a bean package)
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.studentgrade.bean.EnrolledStudentBean;
import com.studentgrade.dao.CourseEnrollmentDao;

public class CourseEnrollmentServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private CourseEnrollmentDao enrollDao;
	
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
		try {
			enrollDao = new CourseEnrollmentDao();

		}catch(Exception e) {
			throw new ServletException("failed to init;ized Dao" , e);
		}
		
	}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            out.print("{\"status\":\"error\",\"message\":\"No action specified\"}");
            return;
        }

        try {
            switch (action) {
                case "addStudent":
                    handleAddStudent(request, response, out);
                    break;

                case "dropStudent":
                    handleDropStudent(request, response, out);
                    break;


                case "countActiveStudents":
                    handleCountActiveStudents(request, response, out);
                    break;

                default:
                    out.print("{\"status\":\"error\",\"message\":\"Invalid action\"}");
            }
        } catch (SQLException e) {
            out.print("{\"status\":\"error\",\"message\":\"" + e.getMessage().replace("\"", "\\\"") + "\"}");
        }
    }

    private void handleAddStudent(HttpServletRequest request, HttpServletResponse response, PrintWriter out) throws SQLException {
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int studentId = Integer.parseInt(request.getParameter("studentId"));

        boolean success = enrollDao.addStudent(courseId, studentId);
        if (success) {
            out.print("{\"status\":\"success\",\"message\":\"Student enrolled successfully\"}");
        } else {
            out.print("{\"status\":\"error\",\"message\":\"Failed to enroll student\"}");
        }
    }

    private void handleDropStudent(HttpServletRequest request, HttpServletResponse response, PrintWriter out) throws SQLException {
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int studentId = Integer.parseInt(request.getParameter("studentId"));

        boolean success = enrollDao.dropStudent(courseId, studentId);
        if (success) {
            out.print("{\"status\":\"success\",\"message\":\"Student dropped successfully\"}");
        } else {
            out.print("{\"status\":\"error\",\"message\":\"Failed to drop student\"}");
        }
    }



    private void handleCountActiveStudents(HttpServletRequest request, HttpServletResponse response, PrintWriter out) throws SQLException {
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int count = enrollDao.countActiveStudents(courseId);
        out.print("{\"status\":\"success\",\"count\":" + count + "}");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}