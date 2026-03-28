package com.studentgrade.StudentController;

import java.io.IOException;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentCourseDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student/my-courses")
public class StudentCourseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentCourseDao courseDao;

    @Override
    public void init() {
        courseDao = new StudentCourseDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User student = (User) session.getAttribute("user");

        if (student == null || !"student".equalsIgnoreCase(student.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        List<Course> studentCourses = courseDao.getCoursesByStudentId(student.getUserId());
        request.setAttribute("studentCourses", studentCourses);

        request.getRequestDispatcher("/student/my-course.jsp").forward(request, response);
    }
}
