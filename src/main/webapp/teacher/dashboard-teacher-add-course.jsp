<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.studentgrade.bean.User"%>
<%
User loggedInUser = (User) session.getAttribute("user");

if (loggedInUser == null || !loggedInUser.getRole().toLowerCase().equals("teacher")) {


	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;

}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Add New Course | Teacher Portal</title>
<!-- External CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dashboard-teacher-add-course.css">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
	<%@ include file="/app/loading.jsp" %>


	<div class="sidebar">
		<div class="profile-section">
			<div class="profile-img">
				<i class="fas fa-chalkboard-teacher"></i>
			</div>
			<div class="profile-name"><%=loggedInUser.getFullName()%></div>
			<div class="profile-role">TEACHER</div>
		</div>

		<ul class="sidebar-nav">
			<li><a 
				href="${pageContext.request.contextPath}/teacher-dashboard"><i
					class="fas fa-home"></i> <span>Dashboard</span></a></li>
			<li><a class="active" href="${pageContext.request.contextPath}/add-course"><i
					class="fas fa-plus-circle"></i> <span>Add Course</span></a></li>
			<li><a href="${pageContext.request.contextPath}/courseDetails"
				><i class="fas fa-book"></i> <span>My
						Courses</span></a></li>
			<li><a href="${pageContext.request.contextPath}/gradesview"><i
					class="fas fa-graduation-cap"></i> <span>View Grades</span></a></li>

			<li><a href="${pageContext.request.contextPath}/My-profile"><i
					class="fas fa-user-circle"></i> <span>My Profile</span></a></li>
			<li><a href="${pageContext.request.contextPath}/logout"> <i
					class="fas fa-sign-out-alt"></i> <span>Logout</span>
			</a></li>
		</ul>
	</div>

	<div class="main-content">

		<div class="top-navbar">
			<div class="title">Add New Course</div>

		</div>

		<div class="add-course-container">

			<%
			String successMsg = (String) request.getAttribute("success");
			String errorMsg = (String) request.getAttribute("error");

			if (successMsg != null) {
			%>
			<div class="alert alert-success">
				<i class="fas fa-check-circle"></i>
				<%=successMsg%>
			</div>
			<%
			}

			if (errorMsg != null) {
			%>
			<div class="alert alert-error">
				<i class="fas fa-exclamation-circle"></i>
				<%=errorMsg%>
			</div>
			<%
			}
			%>

			<div class="form-header">
				<h2>Create a New Course</h2>
				<p>Step 1: Select your department → Step 2: Use templates or
					enter course details</p>
			</div>

			<form id="addCourseForm"
				action="${pageContext.request.contextPath}/add-course" enctype="multipart/form-data" method="POST">

				<input type="hidden" name="teacherId"
					value="<%=loggedInUser.getUserId()%>">

				<div class="form-group department-group">
					<label for="department"><i class="fas fa-building"></i>
						Department *</label> <select id="department" name="department"
						class="form-control" required>
						<option value="" disabled selected>Select your department
							(required first)</option>



						<option value="Information Engineering">Information
							Engineering</option>
						<option value="Artificial Intelligence (AI)">Artificial
							Intelligence (AI)</option>
						<option value="Science">Science</option>
						<option value="Music">Music</option>


						<option value="Mathematics">Mathematics</option>
						<option value="Physics">Physics</option>
						<option value="Computer Science">Computer Science</option>
					</select> <small class="form-hint">Courses are tied to your selected
						department</small>
				</div>

				<div id="courseTemplates" class="template-section hidden">
					<h4>Quick Templates (Click to Auto-Fill)</h4>
					<div class="template-buttons" id="templateButtonsContainer">
					</div>
				</div>

				<div id="courseDetails" class="course-details-section hidden">
					<div class="form-group">
						<label for="courseCode"><i class="fas fa-hashtag"></i>
							Course Code *</label> <input type="text" id="courseCode"
							name="courseCode" class="form-control"
							placeholder="e.g., AI-101, IE-202" pattern="[A-Za-z0-9\-]+"
							title="Use format: DEPT-XXX (no spaces/special chars)" required>
						<small id="courseCodeHint" class="form-hint">Select a
							department for a pre-filled prefix</small>
					</div>

					<div class="form-group">
						<label for="courseName"><i class="fas fa-book"></i> Course
							Name *</label> <input type="text" id="courseName" name="courseName"
							class="form-control"
							placeholder="e.g., Intro to Machine Learning, Data Structures"
							required>
					</div>

					<div class="form-row">
						<div class="form-group col-3">
							<label for="credits"><i class="fas fa-star"></i> Credits
							</label> <input type="number" id="credits" name="credits"
								class="form-control" placeholder="3" min="1" max="10" required>
						</div>
						<div class="form-group col-4">
							<label for="semester"><i class="fas fa-calendar"></i>
								Semester </label> <select id="semester" name="semester"
								class="form-control" required>
								<option value="" disabled selected>Select semester</option>
								<option value="Fall 2024">Fall 2024</option>
								<option value="Spring 2025">Spring 2025</option>
								<option value="Summer 2025">Summer 2025</option>
							</select>
						</div>
						<div class="form-group col-5">
							<label for="courseDuration"><i class="fas fa-clock"></i>
								Duration </label> <input type="text" id="courseDuration"
								name="courseDuration" class="form-control"
								placeholder="16 Weeks, 8 Weeks, Full Year" required>
						</div>
					</div>

					<div id="departmentSpecificFields"
						class="department-fields-section"></div>

					<label for="courseImage"><i class="fas fa-image"></i>
						Course Image</label> <input type="file" id="courseImage"
						name="courseImage" accept="image/*"> <small
						class="form-hint"> Upload an image for this course</small>
				</div>



				<button type="submit" id="submitCourseBtn" class="btn-submit"
					disabled>
					<i class="fas fa-save"></i> Create Course
				</button>
			</form>
		</div>
	</div>

	<script
		src="${pageContext.request.contextPath}/js/teacher-add-course.js"></script>
</body>
</html>