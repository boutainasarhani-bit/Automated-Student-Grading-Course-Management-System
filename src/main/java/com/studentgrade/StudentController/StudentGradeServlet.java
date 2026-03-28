package com.studentgrade.StudentController;

import java.io.IOException;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.StudentCourseGrade;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentCourseDao;
import com.studentgrade.studentdao.StudentGradeDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student/grades")
public class StudentGradeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentCourseDao courseDao;
    private StudentGradeDao gradeDao;

    @Override
    public void init() throws ServletException {
        super.init();
        courseDao = new StudentCourseDao();
        gradeDao = new StudentGradeDao();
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
        if (login == null || login.getRole() == null || !"student".equalsIgnoreCase(login.getRole().trim())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int studentId = login.getUserId();

        List<Course> studentCourses = courseDao.getCoursesByStudentId(studentId);
        request.setAttribute("studentCourses", studentCourses);

        String courseIdParam = request.getParameter("courseId");
        Integer courseId = null;
        if (courseIdParam != null && !courseIdParam.isEmpty()) {
            try {
                courseId = Integer.parseInt(courseIdParam);
            } catch (NumberFormatException e) {
                courseId = null;
            }
        }

        List<StudentCourseGrade> grades = gradeDao.getGradesByStudent(studentId, courseId);
        request.setAttribute("grades", grades);

        request.getRequestDispatcher("/student/grade-view.jsp")
               .forward(request, response);
    }
}
