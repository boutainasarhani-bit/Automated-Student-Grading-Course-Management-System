package com.studentgrade.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.studentgrade.bean.StudentCourseGrade;
import com.studentgrade.bean.User;
import com.studentgrade.dao.TeacherGradeDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ExportGradesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private TeacherGradeDao gradeDao = new TeacherGradeDao();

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
        String courseIdParam = request.getParameter("courseId");

        List<StudentCourseGrade> grades;
        String fileName = "grades.csv";

        if (courseIdParam != null && !courseIdParam.isEmpty()) {
            int courseId = Integer.parseInt(courseIdParam);
            grades = gradeDao.getGradesByCourse(courseId, teacherId);
            fileName = "grades_course_" + courseId + ".csv";
        } else {
            grades = gradeDao.getAllGradesForTeacher(teacherId);
        }

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        PrintWriter writer = response.getWriter();

        // CSV Header
        writer.println("Student ID,Student Name,Email,Course,Course Code,Total Obtained,Total Possible,Percentage,Grade,Status");

        for (StudentCourseGrade g : grades) {
            String status;
            if (g.getTotalPossible().intValue() == 0) {
                status = "Missing";
            } else if (g.getPercentage().doubleValue() >= 60) {
                status = "Passing";
            } else {
                status = "Failing";
            }

            writer.printf("%d,%s,%s,%s,%s,%.2f,%.2f,%.2f,%s,%s\n",
                    g.getStudentId(),
                    g.getStudentName(),
                    g.getStudentEmail(),
                    g.getCourseName(),
                    g.getCourseCode(),
                    g.getTotalObtained(),
                    g.getTotalPossible(),
                    g.getPercentage(),
                    g.getGrade(),
                    status
            );
        }

        writer.flush();
        writer.close();
    }
}
