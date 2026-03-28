

package com.studentgrade.controller;



import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.google.gson.Gson;
import com.studentgrade.bean.TaskBean;
import com.studentgrade.dao.TaskDao;
import com.studentgrade.bean.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;




@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 10 * 1024 * 1024, maxRequestSize = 20 * 1024 * 1024)
public class AddTaskServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "Assessment/tasks";
	private TaskDao taskDao;



	@Override
	public void init() throws ServletException {

		taskDao = new TaskDao();

	}



	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		Gson gson = new Gson();

		String action = request.getParameter("action");

		if ("addTask".equals(action)) {


			handleAddTask(request, response, out, gson);

		} else {


			out.print(gson.toJson(new JsonResponse(false, "Invalid action")));

		}

		out.flush();

	}



	private void handleAddTask(HttpServletRequest request, HttpServletResponse response, PrintWriter out, Gson gson)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (login == null || !"teacher".equalsIgnoreCase(login.getRole())) {


			out.print(gson.toJson(new JsonResponse(false, "You must be logged in as a teacher")));
			return;

		}

		try {


			int courseId = Integer.parseInt(request.getParameter("courseId"));
			int teacherId = login.getUserId();
			String taskTitle = request.getParameter("taskTitle");
			String taskDescription = request.getParameter("taskDescription");
			String taskType = request.getParameter("taskType");
			String deadlineStr = request.getParameter("deadline");

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
			Date deadline = sdf.parse(deadlineStr);

			Part filePart = request.getPart("taskFile");
			String filePath = null;

			if (filePart != null && filePart.getSize() > 0) {


				String uploadDirPath = request.getServletContext().getRealPath("/" + UPLOAD_DIR);
				File uploadDir = new File(uploadDirPath);
				if (!uploadDir.exists())
					uploadDir.mkdirs();

				String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
				filePart.write(uploadDirPath + File.separator + fileName);
				filePath = UPLOAD_DIR + "/" + fileName;

			}

			TaskBean task = new TaskBean(courseId, teacherId, taskTitle, taskDescription, deadline, taskType, filePath);
			boolean success = taskDao.addTask(task);

			if (success) {


				out.print(gson.toJson(new JsonResponse(true, "Task added successfully")));

			} else {


				out.print(gson.toJson(new JsonResponse(false, "Failed to add task")));

			}

		} catch (Exception e) {


			e.printStackTrace();
			out.print(gson.toJson(new JsonResponse(false, "Error occurred: " + e.getMessage())));

		}

	}



	private static class JsonResponse {

		boolean success;
		String message;



		JsonResponse(boolean success, String message) {

			this.success = success;
			this.message = message;

		}



	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET not supported for adding tasks");

	}



}
