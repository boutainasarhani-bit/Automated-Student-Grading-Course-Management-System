

package com.studentgrade.controller;



import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.studentgrade.bean.CourseResources;
import com.studentgrade.bean.EnrolledStudentBean;
import com.studentgrade.bean.TaskOverviewBean;
import com.studentgrade.bean.User;
import com.studentgrade.dao.CourseDao;
import com.studentgrade.dao.CourseEnrollmentDao;
import com.studentgrade.dao.CourseResourcesDao;
import com.studentgrade.dao.TaskDao;




// Enable file uploads 
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, maxFileSize = 1024 * 1024 * 10, maxRequestSize = 1024 * 1024 * 15)
public class CourseResourcesServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CourseResourcesDao resourcesDAO = new CourseResourcesDao();
	private final CourseEnrollmentDao entrollDao = new CourseEnrollmentDao();

    private CourseEnrollmentDao enrollDao;
    private TaskDao taskDao;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            enrollDao = new CourseEnrollmentDao();
            taskDao = new TaskDao();
        } catch (Exception e) {
            throw new ServletException("Failed to initialize enrollDao", e);
        }
    }


	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();

		String action = request.getParameter("action");

		if (action == null || action.isEmpty()) {


			out.print("{\"status\":\"error\",\"message\":\"No action specified\"}");
			return;

		}

		try {


			switch (action) {


			//  Upload a new resource (file/link)
			case "uploadResource":
				handleUploadResource(request, response, out);
				break;

			//  Get list of course resources
			case "getCourseResources":
				handleGetCourseResources(request, response);
				break;

			//  Delete a resource
			case "deleteResource":
				handleDeleteResource(request, response, out);
				break;

			case "deleteCourse":
				deleteCouse(request, response);
				break;
				
				// get entrolled student this is not working with ajax but the rest depend on ajax 
			case "getEnrolledStudents":
				getEnrolledStudents(request, response);
				break;
				
				
			case "addStudentToCourse":
				addStudentToCourse(request, response);
				break;


			default:
				out.print("{\"status\":\"error\",\"message\":\"Invalid action\"}");

			}

		} catch (SQLException e) {


			out.print("{\"status\":\"error\",\"message\":\"" + e.getMessage().replace("\"", "\\\"") + "\"}");

		}

	}



	private void handleUploadResource(HttpServletRequest request, HttpServletResponse response, PrintWriter out)
			throws SQLException, IOException, ServletException {

		int courseId = Integer.parseInt(request.getParameter("courseId"));
		int teacherId = Integer.parseInt(request.getParameter("teacherId"));
		String resourceName = request.getParameter("resourceName");
		String resourceType = request.getParameter("resourceType");
		String description = request.getParameter("description");

		String filePath = null;
		String linkUrl = null;
		long fileSize = 0;

		if (!"link".equals(resourceType)) {


			String uploadFilePath = request.getServletContext().getRealPath("/uploads");
			File uploadDir = new File(uploadFilePath);
			if (!uploadDir.exists())
				uploadDir.mkdirs();

			Part filePart = request.getPart("resourceFile");

			if (filePart != null && filePart.getSize() > 0) {


				String fileName = extractFileName(filePart);
				fileName = System.currentTimeMillis() + "_" + fileName;

				filePart.write(uploadFilePath + File.separator + fileName);

				filePath = "uploads/" + fileName;

				fileSize = filePart.getSize();

			} else {


				out.print("{\"status\":\"error\",\"message\":\"No file uploaded\"}");
				out.flush();
				return;

			}

		} else {


			linkUrl = request.getParameter("resourceLink");

			if (linkUrl == null || linkUrl.isEmpty()) {


				out.print("{\"status\":\"error\",\"message\":\"Link URL is required\"}");
				out.flush();
				return;

			}

		}

		boolean success = resourcesDAO.uploadResource(courseId, teacherId, resourceName, resourceType, filePath,
				linkUrl, fileSize, description);

		if (success) {


			out.print("{\"status\":\"success\",\"message\":\"Resource uploaded successfully\"}");

		} else {


			out.print("{\"status\":\"error\",\"message\":\"Failed to upload resource\"}");

		}

		out.flush();

	}



	// Extract file name from Part helper method
	private String extractFileName(Part part) {

		String contentDisp = part.getHeader("content-disposition");
		String[] items = contentDisp.split(";");

		for (String s : items) {


			if (s.trim().startsWith("filename")) {


				return s.substring(s.indexOf("=") + 2, s.length() - 1);

			}

		}

		return "";

	}



	private void handleGetCourseResources(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		int courseId = Integer.parseInt(request.getParameter("courseId"));
		List<CourseResources> resources = resourcesDAO.getCourseResources(courseId);

		Map<String, Object> result = new HashMap<>();
		result.put("status", "success");
		result.put("resources", resources);

		String json = new Gson().toJson(result);

		try (PrintWriter out = response.getWriter()) {


			out.print(json);

		}

	}



	private void handleDeleteResource(HttpServletRequest request, HttpServletResponse response, PrintWriter out)
			throws SQLException, IOException {

		int resourceId = Integer.parseInt(request.getParameter("resourceId"));
		String filePath = request.getParameter("filePath"); 

		if (filePath != null && !filePath.isEmpty()) {


			String applicationPath = request.getServletContext().getRealPath("");
			String fullFilePath = applicationPath + File.separator + filePath;
			File file = new File(fullFilePath);
			if (file.exists())
				file.delete();

		}

		boolean success = resourcesDAO.deleteResource(resourceId);

		if (success) {


			out.print("{\"status\":\"success\",\"message\":\"Resource deleted successfully\"}");

		} else {


			out.print("{\"status\":\"error\",\"message\":\"Failed to delete resource\"}");

		}

	}



	public void deleteCouse(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (session == null || login == null || !login.getRole().toLowerCase().equals("teacher")) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp?error=only_teachers_can_create_courses");
			return;

		}

		int courseId = Integer.parseInt(request.getParameter("courseId"));
		boolean success = new CourseDao().deleteCourse(courseId);

		PrintWriter out = response.getWriter();

		if (success) {


			out.print("{\"status\":\"success\"}");

		} else {


			out.print("{\"status\":\"error\",\"message\":\"Could not delete course\"}");

		}

		out.flush();

	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doPost(request, response);

	}



	private void getEnrolledStudents(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (login == null || !"teacher".equalsIgnoreCase(login.getRole())) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp?error=only_teachers_can_view_students");
			return;

		}

		int teacherId = login.getUserId(); 

		String courseIdParam = request.getParameter("courseId");

		if (courseIdParam == null) {


			response.sendRedirect(request.getContextPath() + "/teacher/course.jsp?error=missing_course_id");
			return;

		}

		int courseId;

		try {


			courseId = Integer.parseInt(courseIdParam);

		} catch (NumberFormatException e) {


			response.sendRedirect(request.getContextPath() + "/teacher/course.jsp?error=invalid_course_id");
			return;

		}

		try {


			List<EnrolledStudentBean> students = entrollDao.getStudentsByCourseForTeacher(courseId, teacherId);

			
			
			
			List<TaskOverviewBean> tasks = taskDao.getTaskOverviewByCourse(courseId, teacherId);


			request.setAttribute("students", students);
	        request.setAttribute("tasks", tasks);


			request.getRequestDispatcher("/teacher/course.jsp").forward(request, response);
			return;

		} catch (Exception e) {


			e.printStackTrace();
			request.setAttribute("errorMessage", "Error fetching students: " + e.getMessage());
			request.getRequestDispatcher("/teacher/course.jsp").forward(request, response);

		}

	}
	
	
	
	
	public void addStudentToCourse(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (login == null || !"teacher".equalsIgnoreCase(login.getRole())) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp?error=only_teachers_can_view_students");
			return;

		}
		
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            int studentId = Integer.parseInt(request.getParameter("studentId"));

            boolean added = enrollDao.addStudent(courseId, studentId);

            if (added) {
                out.print(gson.toJson(new Response(true, "Student added successfully")));
            } else {
                out.print(gson.toJson(new Response(false, "Failed to add student")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            out.print(gson.toJson(new Response(false, e.getMessage())));
        } catch (NumberFormatException e) {
            out.print(gson.toJson(new Response(false, "Invalid course or student ID")));
        }

        out.flush();
    }

	   private class Response {
	        boolean success;
	        String message;

	        Response(boolean success, String message) {
	            this.success = success;
	            this.message = message;
	        }
	    
    }
		
	



}