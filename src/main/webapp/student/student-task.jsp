<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.studentgrade.bean.User"%>
<%@ page import="com.studentgrade.bean.TeacherTaskViewBean"%>
<%@ page import="java.net.URLEncoder"%>
<%@ page import="java.nio.file.Paths"%>


<%
User loggedInUser = (User) session.getAttribute("user");

if (loggedInUser == null || !"student".equalsIgnoreCase(loggedInUser.getRole())) {


	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;

}

TeacherTaskViewBean task = (TeacherTaskViewBean) request.getAttribute("task");

if (task == null) {
%>
<h2>No task found.</h2>
<%
return;

}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Student Portal</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dashboard-teacher.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/task-tracking.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

</head>
<body>
	<%@ include file="/app/loading.jsp" %>


	<div class="sidebar">
		<div class="profile-section">
			<div class="profile-img">
				<i class="fas fa-user-graduate"></i>
			</div>
			<div class="profile-name"><%=loggedInUser.getFullName()%></div>
			<div class="profile-role">STUDENT</div>
		</div>

		<ul class="sidebar-nav">
			<li><a
				href="${pageContext.request.contextPath}/student/dashboard"><i
					class="fas fa-home"></i> <span>Dashboard</span></a></li>
			<li><a
				href="${pageContext.request.contextPath}//student/my-courses"><i
					class="fas fa-book"></i> <span>My Courses</span></a></li>

			<li><a href="${pageContext.request.contextPath}/logout"> <i
					class="fas fa-sign-out-alt"></i> <span>Logout</span>
			</a></li>
		</ul>
	</div>

	<div class="main-content">

		<div class="top-navbar">
			<div class="title">
				Department:
				<%=task.getDepartment()%>
				| Course:
				<%=task.getCourse_name()%>
				| Code:
				<%=task.getCourse_code()%>
			</div>
		</div>

		<div class="section">
			<div class="task-info-card">

				<div class="task-info-header">
					<h3>
						<%=task.getTaskType()%>:
						<%=task.getTaskTitle()%>
					</h3>

					<span class="task-due-date"> <i class="fas fa-calendar"></i>
						Due: <%=task.getDeadline()%>
					</span>
				</div>

				<div class="task-description">
					<p>
						<strong>Description:</strong><br>
						<%=task.getTask_description()%>
					</p>

				</div>

				<%
				if (task.getTaskfile_path() != null && !task.getTaskfile_path().isEmpty()) {


					String encodedPath = URLEncoder.encode(task.getTaskfile_path(), "UTF-8");
				%>
				<div class="task-file">
					<a
						href="<%=request.getContextPath()%>/download-task-file?path=<%=encodedPath%>">
						<i class="fas fa-file"></i> Download Task File
					</a>
				</div>
				<%
				}
				%>



			</div>
		</div>

		<div class="section">
			<div class="section-header">
				<h2>Your Submission</h2>
			</div>
			<h2>Scores : <%=(task.getMarksObtained() != null) ? task.getMarksObtained().intValue() : 0%></h2>

			<%
			if (task.getSubmittedAt() != null) {
			%>
			<div class="alert alert-success">
				<i class="fas fa-check-circle"></i> Submitted on:
				<%=task.getSubmittedAt()%>
			</div>
			<%
			}
			%>

			<form action="<%=request.getContextPath()%>/student/student-task"
				method="post" enctype="multipart/form-data"
				class="student-submission-form">

				<input type="hidden" name="taskId" value="<%=task.getTaskId()%>">

				<div class="form-group">
					<label>Your Answer</label>
					<textarea name="submissionText" rows="6"
						placeholder="Write your answer here..." required><%=task.getSubmissionText() != null ? task.getSubmissionText() : ""%></textarea>
				</div>

				<div class="form-group">
					<label>Upload Files (optional)</label> <input type="file"
						name="submissionFiles" multiple>
				</div>

				<%
				if (task.getSubmissionFiles() != null && !task.getSubmissionFiles().isEmpty()) {


					for (String filePath : task.getSubmissionFiles().split(",")) {
				%>
				<a href="<%=request.getContextPath()%>/<%=filePath.trim()%>"
					target="_blank"> <i class="fas fa-file"></i> <%=new java.io.File(filePath.trim()).getName()%>
				</a><br>
				<%
				}

				}
				%>



				<div class="form-actions">
					<button type="submit" class="btn btn-primary">
						<i class="fas fa-paper-plane"></i>
						<%=task.getSubmittedAt() == null ? "Submit Task" : "Resubmit Task"%>
					</button>
				</div>

			</form>
		</div>
	</div>

</body>
</html>
