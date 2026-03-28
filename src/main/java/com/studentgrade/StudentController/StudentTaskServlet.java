package com.studentgrade.StudentController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.TeacherTaskViewBean;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentTaskDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/student/student-task")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, 
    maxFileSize = 10 * 1024 * 1024, 
    maxRequestSize = 50 * 1024 * 1024 
)
public class StudentTaskServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final StudentTaskDao dao = new StudentTaskDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) request.getSession().getAttribute("user");
        if (loggedInUser == null || !"student".equalsIgnoreCase(loggedInUser.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        String taskIdStr = request.getParameter("taskId");
        if (taskIdStr == null) {
            response.getWriter().write("Task ID missing");
            return;
        }

        int taskId = Integer.parseInt(taskIdStr);

        TeacherTaskViewBean task = dao.getStudentTask(taskId, loggedInUser.getUserId());

        if (task != null && task.getStatusId() == 0) {
            int statusId = dao.createTaskStatus(task.getTaskId(), loggedInUser.getUserId(), task.getTeacherId());
            task.setStatusId(statusId);
        }

        request.setAttribute("task", task);
        request.getRequestDispatcher("/student/student-task.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User loggedInUser = (User) request.getSession().getAttribute("user");
        if (loggedInUser == null || !"student".equalsIgnoreCase(loggedInUser.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int taskId = Integer.parseInt(request.getParameter("taskId"));
        String submissionText = request.getParameter("submissionText");

        List<String> uploadedFilePaths = new ArrayList<>();
        for (Part part : request.getParts()) {
            if (part.getName().equals("submissionFiles") && part.getSize() > 0) {
                String fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();

                File uploadsDir = new File(getServletContext().getRealPath("/uploads"));
                if (!uploadsDir.exists()) uploadsDir.mkdirs();

                File file = new File(uploadsDir, fileName);
                part.write(file.getAbsolutePath());

                uploadedFilePaths.add("uploads/" + fileName);
            }
        }

        String filePathsCSV = String.join(",", uploadedFilePaths);

        StudentTaskDao dao = new StudentTaskDao();
        TeacherTaskViewBean task = dao.getStudentTask(taskId, loggedInUser.getUserId());

        int statusId = task.getStatusId();
        if (statusId == 0) {
            statusId = dao.createTaskStatus(taskId, loggedInUser.getUserId(), task.getTeacherId());
        }

        dao.markOldSubmissionsNotLatest(statusId);

        boolean success = dao.submitTask(statusId, submissionText, filePathsCSV);

        if (success) {
            dao.updateCompletionStatus(statusId, "completed");
            response.sendRedirect(request.getContextPath() + "/student/student-task?taskId=" + taskId);
        } else {
            response.getWriter().println("Failed to submit task. Try again.");
        }
    }


}
