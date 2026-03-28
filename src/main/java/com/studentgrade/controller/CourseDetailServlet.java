package com.studentgrade.controller;

import java.io.IOException;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.dao.CourseDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CourseDetailServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        HttpSession session = request.getSession();
	        User login = (User) session.getAttribute("user");

	        if (login == null || !login.getRole().equalsIgnoreCase("teacher")) {
	            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	            return;
	        }

	        CourseDao courseDao = new CourseDao();
	        List<Course> teacherCourses = courseDao.getCoursesByTeacherId(login.getUserId());
	        request.setAttribute("teacherCourses", teacherCourses);
	        request.getRequestDispatcher("/teacher/my-course.jsp").forward(request, response);
	    
	}

}
