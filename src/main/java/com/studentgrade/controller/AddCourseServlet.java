

package com.studentgrade.controller;



import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.User;
import com.studentgrade.dao.CourseDao;
import com.studentgrade.util.dataValidation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;




@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 1, maxFileSize = 1024 * 1024 * 10, maxRequestSize = 1024 * 1024 * 15)

public class AddCourseServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private CourseDao courseDao;
	private static final String ADD_COURSE = "/teacher/dashboard-teacher-add-course.jsp";
	private static final String MY_COURSE = "/courseDetails";



	@Override
	public void init() throws ServletException {

		courseDao = new CourseDao();

	}



	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (session == null || login == null || !login.getRole().toLowerCase().equals("teacher")) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp?error=only_teachers_can_create_courses");
			return;

		}

		int teacherId = login.getUserId();

		String department = request.getParameter("department");
		String courseCode = request.getParameter("courseCode").trim();
		String courseName = request.getParameter("courseName").trim();
		String creditsStr = request.getParameter("credits");
		String semester = request.getParameter("semester");
		String courseDuration = request.getParameter("courseDuration").trim();

		String deptSpecificValue = "";
		String deptSpecificLabel = "";

		switch (department) {


		case "Information Engineering":
			deptSpecificValue = request.getParameter("progLang");
			deptSpecificLabel = "Programming Language";
			break;

		case "Artificial Intelligence (AI)":
			deptSpecificValue = request.getParameter("aiSubfield");
			deptSpecificLabel = "AI Subfield";
			break;

		case "Science":
			deptSpecificValue = request.getParameter("courseType");
			deptSpecificLabel = "Course Type";
			break;

		case "Music":
			deptSpecificValue = request.getParameter("instrument");
			deptSpecificLabel = "Instrument/Genre";
			break;

		case "Mathematics":
			deptSpecificValue = request.getParameter("mathLevel");
			deptSpecificLabel = "Difficulty Level";
			break;

		case "Physics":
			deptSpecificValue = request.getParameter("physBranch");
			deptSpecificLabel = "Physics Branch";
			break;

		case "Computer Science":
			deptSpecificValue = request.getParameter("csFocus");
			deptSpecificLabel = "Focus Area";
			break;

		default:
			deptSpecificValue = "N/A";
			deptSpecificLabel = "Unspecified";
			break;

		}

		String errorMsg = dataValidation.validateFormData(courseCode, courseName, creditsStr, deptSpecificValue);

		if (errorMsg != null) {


			request.setAttribute("error", errorMsg);
			request.getRequestDispatcher(ADD_COURSE).forward(request, response);
			return;

		}

		int credits = Integer.parseInt(creditsStr);

		if (courseDao.isCourseCodeDuplicate(courseCode, department)) {


			request.setAttribute("error", "Course code " + courseCode + " already exists in " + department);
			request.getRequestDispatcher(ADD_COURSE).forward(request, response);
			return;

		}

	


		Course course = new Course();
		course.setDepartment(department);
		course.setCourseCode(courseCode);
		course.setCourseName(courseName);
		course.setCredits(credits);
		course.setSemester(semester);
		course.setCourseDuration(courseDuration);
		course.setDeptSpecificValue(deptSpecificValue);
		course.setDeptSpecificLabel(deptSpecificLabel);
		course.setTeacherId(teacherId);
		Part filePart = request.getPart("courseImage");
		String courseImagePath = null;

		if (filePart != null && filePart.getSize() > 0) {
		    final String UPLOAD_DIR = "course-images";
		    String uploadDirPath = request.getServletContext().getRealPath("/" + UPLOAD_DIR);
		    File uploadDir = new File(uploadDirPath);
		    if (!uploadDir.exists()) uploadDir.mkdirs();

		    String fileName = System.currentTimeMillis() + "_" + Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
		    filePart.write(uploadDirPath + File.separator + fileName);

		    courseImagePath = UPLOAD_DIR + "/" + fileName;
		    course.setCourseImage(courseImagePath);
		}

		boolean isAdded = courseDao.addCourse(course);

		if (isAdded) {


			response.sendRedirect(
					request.getContextPath() + MY_COURSE + "?success=Course " + courseCode + " created successfully!");

		} else {


			request.setAttribute("error", "Failed to create course. Please try again.");
			request.getRequestDispatcher(ADD_COURSE).forward(request, response);

		}

	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		User login = (User) session.getAttribute("user");

		if (session == null || login == null || !login.getRole().toLowerCase().equals("teacher")) {


			response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
			return;

		}

		request.getRequestDispatcher(ADD_COURSE).forward(request, response);

	}



}