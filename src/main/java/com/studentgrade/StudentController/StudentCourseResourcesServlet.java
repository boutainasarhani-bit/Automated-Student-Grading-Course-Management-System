package com.studentgrade.StudentController;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.studentgrade.bean.Course;
import com.studentgrade.bean.CourseResources;
import com.studentgrade.bean.TaskOverviewBean;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentEnrollCourseDao;
import com.studentgrade.studentdao.StudentTaskDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student/course/resources")
public class StudentCourseResourcesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentEnrollCourseDao dao;
    private StudentTaskDao taskDao;

    @Override
    public void init() {
        dao = new StudentEnrollCourseDao();
        taskDao = new StudentTaskDao();       
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	String action = request.getParameter("action");
    	if ("getCourseResources".equals(action)) {
    	    try {


				handleGetCourseResources(request, response);

			} catch (SQLException | IOException e) {


				// TODO Auto-generated catch block
				e.printStackTrace();

			}
    	} else {
    	    viewCourseForStudent(request, response);
    	}

    }

    private void viewCourseForStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User login = (User) session.getAttribute("user");

        if (login == null || !"student".equalsIgnoreCase(login.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp?error=only_students_can_access");
            return;
        }

        int studentId = login.getUserId();
        String courseIdParam = request.getParameter("courseId");

        if (courseIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/student/my-courses.jsp?error=missing_course_id");
            return;
        }

        int courseId;
        try {
            courseId = Integer.parseInt(courseIdParam);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/student/my-courses.jsp?error=invalid_course_id");
            return;
        }

        try {
            if (!dao.isStudentEnrolled(courseId, studentId)) {
                response.sendRedirect(request.getContextPath() + "/student/my-courses.jsp?error=not_enrolled");
                return;
            }
            
            List<TaskOverviewBean> tasks = taskDao.getTasksForStudent(courseId, studentId);


            Course course = dao.getCourseById(courseId);
            request.setAttribute("course", course);
            request.setAttribute("tasks", tasks);

            request.getRequestDispatcher("/student/course.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error fetching course info: " + e.getMessage());
            request.getRequestDispatcher("/student/course.jsp").forward(request, response);
        }
    }

    private void handleGetCourseResources(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        HttpSession session = request.getSession();
        User login = (User) session.getAttribute("user");

        if (login == null || !"student".equalsIgnoreCase(login.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Only students can access resources");
            return;
        }

        int studentId = login.getUserId();
        String courseIdParam = request.getParameter("courseId");
        if (courseIdParam == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing courseId");
            return;
        }

        int courseId;
        try {
            courseId = Integer.parseInt(courseIdParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid courseId");
            return;
        }

        if (!dao.isStudentEnrolled(courseId, studentId)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Not enrolled in this course");
            return;
        }

        List<CourseResources> resources = dao.getResourcesByCourse(courseId);

        Map<String, Object> result = new HashMap<>();
        result.put("status", "success");
        result.put("resources", resources);

        String json = new Gson().toJson(result);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.print(json);
        }
    }
}
