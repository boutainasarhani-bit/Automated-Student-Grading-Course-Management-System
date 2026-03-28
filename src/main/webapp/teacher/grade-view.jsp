<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.List, com.studentgrade.bean.StudentCourseGrade, com.studentgrade.bean.Course"%>
<%@ page import="com.studentgrade.bean.User"%>
<%
// Security: Block non-teachers/non-logged-in users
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
<title>View Grades | Grade Portal</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dashboard-teacher.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/manage-grade.css">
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
			<div class="profile-role"><%=loggedInUser.getRole().toUpperCase()%></div>
		</div>

		<ul class="sidebar-nav">
			<li><a 
				href="${pageContext.request.contextPath}/teacher-dashboard"><i
					class="fas fa-home"></i> <span>Dashboard</span></a></li>
			<li><a href="${pageContext.request.contextPath}/add-course"><i
					class="fas fa-plus-circle"></i> <span>Add Course</span></a></li>
			<li><a href="${pageContext.request.contextPath}/courseDetails"
				><i class="fas fa-book"></i> <span>My
						Courses</span></a></li>
			<li><a class="active" href="${pageContext.request.contextPath}/gradesview"><i
					class="fas fa-graduation-cap"></i> <span>View Grades</span></a></li>

			<li><a href="${pageContext.request.contextPath}/My-profile"><i
					class="fas fa-user-circle"></i> <span>My Profile</span></a></li>
			<li><a href="${pageContext.request.contextPath}/logout"> <i
					class="fas fa-sign-out-alt"></i> <span>Logout</span>
			</a></li>
		</ul>
	</div>

	<!-- Main Content -->
	<div class="main-content">
		<div class="top-navbar">
			<div class="title">View Grades</div>
		</div>

		<div class="section">
			<form method="get" action="<%=request.getContextPath()%>/gradesview">
				<label for="courseSelect">Choose Course</label> <select
					id="courseSelect" name="courseId" onchange="this.form.submit()">
					<option value="">-- Select Course --</option>
					<%
					List<Course> teacherCourses = (List<Course>) request.getAttribute("teacherCourses");
					String selectedCourseId = request.getParameter("courseId");

					if (teacherCourses != null) {


						for (Course course : teacherCourses) {


							int courseId = course.getCourseId();
							String courseName = course.getCourseName();
							String courseCode = course.getCourseCode();
							String selected = "";

							if (selectedCourseId != null && !selectedCourseId.isEmpty()) {


						if (Integer.parseInt(selectedCourseId) == courseId) {


							selected = "selected";

						}

							}
					%>
					<option value="<%=courseId%>" <%=selected%>><%=courseName%>
						(<%=courseCode%>)
					</option>
					<%
					}

					}
					%>
				</select>
			</form>

		</div>

		<div class="section">
			<div class="section-header">
				<h2>Grade Book</h2>
				<%
				String courseIdParam = request.getParameter("courseId");
				String exportLink = request.getContextPath() + "/export-grades";

				if (courseIdParam != null && !courseIdParam.isEmpty()) {


					exportLink += "?courseId=" + courseIdParam;

				}
				%>
				<a href="<%=exportLink%>"><i class="fas fa-download"></i>
					Export Grades</a>
			</div>

			<div class="grade-filters">
				<div class="filter-group">
					<label>Grade Type</label> <select id="gradeType">
						<option>All Grades</option>
						<option>Final Grade</option>
					</select>
				</div>

				<div class="filter-group">
					<label>Search Students</label> <input type="text"
						id="studentSearch" placeholder="Name, ID, or Email">
				</div>

				<div class="filter-group">
					<label>Grade Status</label> <select id="gradeStatus">
						<option>All Students</option>
						<option>Passing</option>
						<option>Failing</option>
						<option>Missing</option>
					</select>
				</div>
			</div>


			<table class="grade-table">
				<thead>
					<tr>
						<th>Student ID</th>
						<th>Student Name</th>
						<th>Total Obtained</th>
						<th>Total Possible</th>
						<th>Percentage</th>
						<th>Grade</th>
						<th>Status</th>
					</tr>
				</thead>
				<tbody>

					<%
					List<StudentCourseGrade> grades = (List<StudentCourseGrade>) request.getAttribute("grades");

					if (grades == null || grades.isEmpty()) {
					%>
					<tr>
						<td colspan="7" style="text-align: center;">No grade data
							available for this course.</td>
					</tr>
					<%
					} else {


					for (StudentCourseGrade g : grades) {


						String status;

						if (g.getTotalPossible().intValue() == 0) {


							status = "Missing";

						} else if (g.getPercentage().doubleValue() >= 60) {


							status = "Passing";

						} else {


							status = "Failing";

						}
					%>
					<tr data-status="<%=status%>" data-grade="<%=g.getGrade()%>"
						data-studentname="<%=g.getStudentName().toLowerCase()%>"
						data-studentid="<%=g.getStudentId()%>"
						data-email="<%=g.getStudentEmail().toLowerCase()%>">
						<td><%=g.getStudentId()%></td>
						<td><%=g.getStudentName()%></td>
						<td><%=g.getTotalObtained()%></td>
						<td><%=g.getTotalPossible()%></td>
						<td><%=g.getPercentage()%>%</td>
						<td><%=g.getGrade()%></td>
						<td><span
							class="grade-status
                            <%=status.equals("Passing") ? "status-passing" : status.equals("Failing") ? "status-failing" : "status-missing"%>">
								<%=status%>
						</span></td>
					</tr>
					<%
					}

					}
					%>

				</tbody>
			</table>
		</div>
	</div>
	<script src="${pageContext.request.contextPath}/js/grade.js"></script>
</body>
</html>
