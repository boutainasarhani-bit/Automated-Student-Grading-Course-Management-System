package com.studentgrade.StudentController;

import java.io.IOException;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentCourseDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class StudentDashBoardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentCourseDao studentDao;

    @Override
    public void init() throws ServletException {
        super.init();
        studentDao = new StudentCourseDao(); 
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	HttpSession session = request.getSession(false);
    	User login = (session != null) ? (User) session.getAttribute("user") : null;

    	if (login == null || !"student".equalsIgnoreCase(login.getRole())) {
    	    response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
    	    return;
    	}

    	int totalCourses = studentDao.countCoursesByStudentId(login.getUserId());
    	int totalEnrolled = studentDao.countEnrolledCourses(login.getUserId());
    	List<Course> courses = studentDao.getCoursesByStudentId(login.getUserId());

    	request.setAttribute("totalCourses", totalCourses);
    	request.setAttribute("totalEnrolled", totalEnrolled);  
    	request.setAttribute("studentCourses", courses);

    	request.getRequestDispatcher("/student/dashboard-student.jsp").forward(request, response);

    }

    
}
