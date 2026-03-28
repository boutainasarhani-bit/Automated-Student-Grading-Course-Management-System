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

public class TeacherDashBoardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CourseDao courseDao;

    @Override
    public void init() throws ServletException {
        super.init();
        courseDao = new CourseDao(); 
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User login = (session != null) ? (User) session.getAttribute("user") : null;

        if (login == null || !"teacher".equalsIgnoreCase(login.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int totalCourses = courseDao.countCoursesByTeacherId(login.getUserId());
        int totalStudents = courseDao.countStudentsByTeacherId(login.getUserId());

        List<Course> courses =
                courseDao.dashboardgetCoursesByTeacherId(login.getUserId());

        request.setAttribute("totalCourses", totalCourses);
        request.setAttribute("totalStudents", totalStudents);
        request.setAttribute("teacherCourses", courses);

        request.getRequestDispatcher("/teacher/dashboard-teacher.jsp")
               .forward(request, response);
    }

    
}
