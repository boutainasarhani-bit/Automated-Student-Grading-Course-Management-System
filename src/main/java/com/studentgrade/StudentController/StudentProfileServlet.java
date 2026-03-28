package com.studentgrade.StudentController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.studentdao.StudentCourseDao;
import com.studentgrade.studentdao.StudentprofileDao;
import com.studentgrade.util.validateprofile;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/student/profile")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5*1024*1024, maxRequestSize = 20*1024*1024)
public class StudentProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentprofileDao profileDao;
    private StudentCourseDao courseDao;

    @Override
    public void init() {
        profileDao = new StudentprofileDao();
        courseDao = new StudentCourseDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null || !"student".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        User profile = profileDao.getUserProfile(user.getUserId());
        List<Course> studentCourses = courseDao.getCoursesByStudentId(user.getUserId());

        request.setAttribute("profile", profile);
        request.setAttribute("studentCourses", studentCourses);

        request.getRequestDispatcher("/student/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("updateProfile".equals(action)) updateProfile(request, response);
        else if ("changePassword".equals(action)) changePassword(request, response);
        else if ("updateProfileImage".equals(action)) updateProfileImage(request, response);
        else response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phoneNumber");

        String error = validateprofile.validateProfileUpdate(fullName, email, phone);
        if (error != null) request.setAttribute("error", error);
        else if (profileDao.updateUserProfile(user.getUserId(), fullName, email, phone)) {
            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhoneNumber(phone);
            session.setAttribute("user", user);
            request.setAttribute("message", "Profile updated successfully!");
        } else request.setAttribute("error", "Failed to update profile!");

        doGet(request, response); 
    }

    private void changePassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String error = validateprofile.validateChangePassword(currentPassword, newPassword, confirmPassword);
        if (error != null) request.setAttribute("error", error);
        else if (!profileDao.checkCurrentPassword(user.getUserId(), currentPassword))
            request.setAttribute("error", "Current password is incorrect!");
        else if (profileDao.updatePassword(user.getUserId(), newPassword))
            request.setAttribute("message", "Password updated successfully!");
        else request.setAttribute("error", "Password update failed!");

        doGet(request, response);
    }

    private void updateProfileImage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        try {
            Part filePart = request.getPart("profileImage");

            if (filePart != null && filePart.getSize() > 0) {

                String originalFileName = Paths.get(filePart.getSubmittedFileName())
                                               .getFileName().toString();

                String fileName = System.currentTimeMillis() + "_" + originalFileName;

                String uploadDir = request.getServletContext()
                        .getRealPath("/uploads/profile");

                File folder = new File(uploadDir);
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                if (user.getProfileImage() != null && !user.getProfileImage().isEmpty()) {
                    File oldFile = new File(
                            request.getServletContext().getRealPath("/") + user.getProfileImage()
                    );
                    if (oldFile.exists()) {
                        oldFile.delete();
                    }
                }

                filePart.write(uploadDir + File.separator + fileName);

                String dbPath = "uploads/profile/" + fileName;

                if (profileDao.setProfileImage(user.getUserId(), dbPath)) {
                    user.setProfileImage(dbPath);
                    session.setAttribute("user", user);
                    request.setAttribute("message", "Profile image updated successfully!");
                } else {
                    request.setAttribute("error", "Failed to update profile image!");
                }

            } else {
                request.setAttribute("error", "No file selected!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error uploading profile image!");
        }

        doGet(request, response);
    }

}
