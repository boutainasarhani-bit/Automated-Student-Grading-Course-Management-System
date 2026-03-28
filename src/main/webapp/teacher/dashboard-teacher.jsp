<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.studentgrade.bean.User,  com.studentgrade.bean.Course, com.studentgrade.dao.CourseDao, java.util.List"%>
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
<title>Teacher Dashboard Home Page</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dashboard-teacher.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
	<%@ include file="/app/loading.jsp" %>

	<div class="sidebar">
		<div class="profile-section">
			<div class="profile-img">
		<%
							String img = loggedInUser.getProfileImage();
							if (img != null && !img.isEmpty()) {
							%>
							<img src="<%=request.getContextPath()%>/<%=img%>"
								 class="profile">
							<%
							} else {
							%>
							<i class="fas fa-user-graduate"></i>
							<%
							}
							%>
			</div>
			<div class="profile-name"><%=loggedInUser.getFullName()%></div>
			<div class="profile-role"><%=loggedInUser.getRole().toUpperCase()%></div>
		</div>

		<ul class="sidebar-nav">
			<li><a class="active"
				href="${pageContext.request.contextPath}/teacher-dashboard"><i
					class="fas fa-home"></i> <span>Dashboard</span></a></li>
			<li><a href="${pageContext.request.contextPath}/add-course"><i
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
			<div class="title"><%=loggedInUser.getRole().toLowerCase()%>
				Dashboard
			</div>
	
		</div>

		<div class="dashboard-cards">
			<div class="card">
				<div class="card-icon courses">
					<i class="fas fa-book"></i>
				</div>
				<div class="card-content">
					<h3><%=request.getAttribute("totalCourses")%></h3>
					<p>Courses Taught</p>
				</div>
			</div>
			<div class="card">
				<div class="card-icon grades">
					<i class="fas fa-graduation-cap"></i>
				</div>
				<div class="card-content">
					<h3><%=request.getAttribute("totalStudents")%></h3>
					<p>Students Enrolled</p>
				</div>
			</div>
			<div class="card">
				<div class="card-icon announcements">
					<i class="fas fa-bell"></i>
				</div>
				<div class="card-content">
					<p>Announcements Posted</p>
					<p>coming soon</p>
				</div>
			</div>

		</div>

		<div class="section">
			<div class="section-header">
				<h2>My Courses</h2>
				<a href="#">View All <i class="fas fa-chevron-right"></i></a>
			</div>

			<div class="course-cards">
				<%
				List<Course> courses = (List<Course>) request.getAttribute("teacherCourses");

				if (courses != null && !courses.isEmpty()) {


					for (Course c : courses) {
				%>

				<a
					href="${pageContext.request.contextPath}/resource?action=getEnrolledStudents&courseId=<%=c.getCourseId()%>">

					<div class="course-card">
						<div class="course-image">
							<%
							String courseImage = c.getCourseImage();
							%>
							<%
							if (courseImage != null && !courseImage.isEmpty()) {
							%>
							<img src="<%=request.getContextPath() + "/" + courseImage%>"
								alt="<%=c.getCourseName()%> cover image"
								onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
							<%
							}
							%>
							</div>
							<div class="no-image"
								style="display: <%=(courseImage == null || courseImage.isEmpty()) ? "flex" : "none"%>;">
								<i class="fas fa-book"></i>
							</div>

							<div class="course-info">
								<h3><%=c.getCourseName()%></h3>
								<div class="course-meta">
									<div class="meta-item">
										<i class="fas fa-user-graduate"></i> 
										<%=c.getStudentCount()%>
									</div>
									<%
									java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd MMM yyyy");
									%>
									<div class="meta-item">
										<i class="fas fa-clock"></i> <span class="meta-text">
											Last Updated: <%=c.getUpdateAt() != null ? sdf.format(c.getUpdateAt()) : "N/A"%>
										</span>
									</div>

								</div>
							</div>
						</div>
				</a>
				<%
				}

				} else {
				%>
				<p>No courses assigned yet.</p>
				<%
				}
				%>
			</div>
		</div>



		<!-- Recent Announcements Section -->
		<div class="section">
			<div class="section-header">
				<h2>Recent Announcements</h2>
				<a href="#">View All <i class="fas fa-chevron-right"></i></a>
			</div>
			<div class="coming-soon">
				<i class="fas fa-bell"></i> comming soon
			</div>
		</div>
	</div>
</body>
</html>