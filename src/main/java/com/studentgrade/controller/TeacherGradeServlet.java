package com.studentgrade.controller;

import java.io.IOException;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.StudentCourseGrade;
import com.studentgrade.bean.User;
import com.studentgrade.dao.TeacherGradeDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
public class TeacherGradeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private TeacherGradeDao gradeDao;

    @Override
    public void init() throws ServletException {
        super.init();
        gradeDao = new TeacherGradeDao();
    }

    @Override
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        User login = (User) session.getAttribute("user");
        if (login == null || !"teacher".equalsIgnoreCase(login.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int teacherId = login.getUserId();
        
        
        
        
        
        List<Course> teacherCourses = gradeDao.getCoursesByTeacher(teacherId);
        request.setAttribute("teacherCourses", teacherCourses);
        
        String courseIdParam = request.getParameter("courseId");

        List<StudentCourseGrade> grades;

        if (courseIdParam != null && !courseIdParam.isEmpty()) {
            int courseId = Integer.parseInt(courseIdParam);
            grades = gradeDao.getGradesByCourse(courseId, teacherId);
        } else {
            grades = gradeDao.getAllGradesForTeacher(teacherId);
        }

        request.setAttribute("grades", grades);
        request.getRequestDispatcher("/teacher/grade-view.jsp")
               .forward(request, response);
    }
}
