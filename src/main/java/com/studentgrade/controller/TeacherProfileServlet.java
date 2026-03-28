package com.studentgrade.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.dao.CourseDao;
import com.studentgrade.dao.ProfileDao;
import com.studentgrade.util.validateprofile;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024, 
	    maxFileSize = 5 * 1024 * 1024,  
	    maxRequestSize = 20 * 1024 * 1024 
	)
public class TeacherProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CourseDao courseDao;
    private ProfileDao profileDao;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            courseDao = new CourseDao();
            profileDao = new ProfileDao();
        } catch (Exception e) {
            throw new ServletException("Failed to initialize DAOs", e);
        }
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

        setTeacherAttributes(request, login.getUserId());
        request.getRequestDispatcher("/teacher/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String action = request.getParameter("action");

    	if ("changePassword".equals(action)) {
    	    changePassword(request, response);
    	} else if ("updateProfile".equals(action)) {
    	    updateInfo(request, response);
    	}else if ("updateProfileImage".equals(action)) {
            updateProfileImage(request, response);
    	} else {
    	    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
    	}

    }

    private void setTeacherAttributes(HttpServletRequest request, int userId) {
        List<Course> teacherCourses = courseDao.getCoursesByTeacherId(userId);
        request.setAttribute("teacherCourses", teacherCourses);
        request.setAttribute("totalCourses", courseDao.countCoursesByTeacherId(userId));
        request.setAttribute("totalStudents", courseDao.countStudentsByTeacherId(userId));
    }

    public void updateInfo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User loggedInUser = (User) session.getAttribute("user");
        if (loggedInUser == null || !"teacher".equalsIgnoreCase(loggedInUser.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int userId = loggedInUser.getUserId();
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");

        String error = validateprofile.validateProfileUpdate(fullName, email, phoneNumber);

        if (error != null) {
            request.setAttribute("error", error);
            setTeacherAttributes(request, userId);
            request.getRequestDispatcher("/teacher/profile.jsp").forward(request, response);
            return;
        }

        boolean updated = profileDao.updateUserProfile(userId, fullName, email, phoneNumber);
        if (updated) {
            loggedInUser.setFullName(fullName);
            loggedInUser.setEmail(email);
            loggedInUser.setPhoneNumber(phoneNumber);
            session.setAttribute("user", loggedInUser);
            request.setAttribute("message", "Profile updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update profile!");
        }

        setTeacherAttributes(request, userId);
        request.getRequestDispatcher("/teacher/profile.jsp").forward(request, response);
    }

    public void changePassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !"teacher".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
            return;
        }

        int userId = user.getUserId();
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String error = validateprofile.validateChangePassword(currentPassword, newPassword, confirmPassword);

        if (error != null) {
            request.setAttribute("error", error);
        } else if (!profileDao.checkCurrentPassword(userId, currentPassword)) {
            request.setAttribute("error", "Current password is incorrect!");
        } else if (profileDao.updatePassword(userId, newPassword)) {
            request.setAttribute("message", "Password updated successfully!");
        } else {
            request.setAttribute("error", "Password update failed!");
        }

        setTeacherAttributes(request, userId);
        request.getRequestDispatcher("/teacher/profile.jsp").forward(request, response);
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

                if (profileDao.updateProfileImage(user.getUserId(), dbPath)) {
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
