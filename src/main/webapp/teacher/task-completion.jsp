<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.studentgrade.bean.User"%>

<%@ page
	import="com.studentgrade.bean.TeacherTaskViewBean, java.util.List"%>
<%@ page import="java.nio.file.Paths"%>

<%
User loggedInUser = (User) session.getAttribute("user");

if (loggedInUser == null || !loggedInUser.getRole().toLowerCase().equals("teacher")) {

	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;

}
%>
<%
List<TeacherTaskViewBean> students = (List<TeacherTaskViewBean>) request.getAttribute("students");
TeacherTaskViewBean taskInfo = (students != null && !students.isEmpty()) ? students.get(0) : null;
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Track Task Completion | Grade Portal</title>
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
			<li><a href="${pageContext.request.contextPath}/courseDetails"><i
					class="fas fa-book"></i> <span>My Courses</span></a></li>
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
			<div class="title">
				Department:
				<%=taskInfo != null ? taskInfo.getDepartment() : "N/A"%>
				| Course:
				<%=taskInfo != null ? taskInfo.getCourse_name() : "N/A"%>
				| Course Code:
				<%=taskInfo != null ? taskInfo.getCourse_code() : "N/A"%>
			</div>

		</div>



		<div class="alert alert-success" id="successAlert"
			style="display: none;">
			<i class="fas fa-check-circle"></i> <span id="successMessage"></span>
		</div>
		<div class="alert alert-error" id="errorAlert" style="display: none;">
			<i class="fas fa-exclamation-circle"></i> <span id="errorMessage"></span>
		</div>

		<div class="section">
			<div class="section-header">
				<h2>Select Course & Task</h2>
			</div>
			<div class="task-filters">
				<div class="filter-group">
					<label for="courseSelect">Course</label> <select id="courseSelect"
						disabled onchange="updateCourse(this.value)">
						<option value="1" selected>coming soon</option>
						<option value="2">Mathematics 201 (MATH201)</option>
						<option value="3">Physics 102 (PHY102)</option>
					</select>
				</div>
				<div class="filter-group">
					<label for="taskSelect">Task Type</label> <select id="taskSelect"
						disabled onchange="loadTaskData(this.value)">
						<option value="assignment1" selected>coming soon</option>
						<option value="assignment2">Assignment 2: Data Structures</option>
						<option value="project1">Project 1: Final Application</option>
						<option value="quiz1">Quiz 1: Fundamentals</option>
						<option value="midterm">Midterm Project</option>
					</select>
				</div>
				<div class="filter-group">
					<label for="taskDueDate"></label> <input type="date"
						id="taskDueDate" value="2025-12-20">
				</div>
				<div class="filter-group">
					<label for="studentFilter">Search Students</label> <input
						type="text" id="studentFilter" placeholder="Name, ID, or Email">
				</div>
				<div class="filter-group">
					<label for="statusFilter">Filter by Status</label> <select
						id="statusFilter" onchange="filterByStatus(this.value)">
						<option value="all" selected>All Students</option>
						<option value="completed">Completed</option>
						<option value="pending">Pending</option>
						<option value="overdue">Overdue</option>
					</select>
				</div>
			</div>
			<%
			int totalStudents = 0;
			int completedCount = 0;
			int pendingCount = 0;
			int overdueCount = 0;

			java.util.Date now = new java.util.Date();

			if (students != null) {
				totalStudents = students.size();

				for (TeacherTaskViewBean s : students) {
					if ("completed".equalsIgnoreCase(s.getCompletionStatus())) {
				completedCount++;
					} else if ("pending".equalsIgnoreCase(s.getCompletionStatus())) {
				if (s.getDeadline() != null && now.after(s.getDeadline())) {
					overdueCount++;
				} else {
					pendingCount++;
				}
					}
				}
			}
			%>

			<div class="task-info-card">
				<div class="task-info-header">
					<h3>
						<%=taskInfo.getTaskType()%>:
						<%=taskInfo.getTaskTitle()%>
					</h3>
					<span class="task-due-date"> <i class="fas fa-calendar"></i>
						Due: <%=taskInfo.getDeadline()%>
					</span>
				</div>

				<div class="task-description">
					<p>
						<strong>Task Description:</strong>
						<%=taskInfo.getTask_description()%>
					</p>
				</div>

				<div class="task-stats">
					<div class="stat-item">
						<span class="stat-value"><%=totalStudents%></span> <span
							class="stat-label">Total Students</span>
					</div>

					<div class="stat-item completed">
						<span class="stat-value"><%=completedCount%></span> <span
							class="stat-label">Completed</span>
					</div>

					<div class="stat-item pending">
						<span class="stat-value"><%=pendingCount%></span> <span
							class="stat-label">Pending</span>
					</div>

					<div class="stat-item overdue">
						<span class="stat-value"><%=overdueCount%></span> <span
							class="stat-label">Overdue</span>
					</div>
				</div>
			</div>

		</div>

		<div class="section">
			<div class="section-header">
				<h2>Student Submissions</h2>
				<div class="card-actions">
					<button class="btn btn-primary" id="saveAllBtn">
						<i class="fas fa-save"></i> Save All Changes
					</button>
					<button class="btn btn-warning" id="remindPendingBtn">
						<i class="fas fa-bell"></i> Remind Pending Students
					</button>
				</div>
			</div>
			<div class="student-cards-container">
				<%
				if (students == null || students.isEmpty()) {
				%>
				<div class="alert alert-info">No students found for this task.</div>
				<%
				} else {

				for (TeacherTaskViewBean stu : students) {

					String statusClass = "pending";

					if ("completed".equalsIgnoreCase(stu.getCompletionStatus())) {

						statusClass = "completed";

					} else if ("overdue".equalsIgnoreCase(stu.getCompletionStatus())) {

						statusClass = "overdue";

					}
				%>
				<div class="student-task-card"
					data-student-id="<%=stu.getStudentId()%>"
					data-student-name="<%=stu.getStudentName()%>"
					data-student-email="<%=stu.getStudentEmail()%>"
					data-status="<%=statusClass%>"
					data-submitted-at="<%=stu.getSubmittedAt() != null ? stu.getSubmittedAt() : ""%>"
					data-marks="<%=stu.getMarksObtained() != null ? stu.getMarksObtained() : 0%>"
					data-feedback="<%=stu.getFeedback() != null ? stu.getFeedback() : ""%>"
					data-submission-text="<%=stu.getSubmissionText() != null ? stu.getSubmissionText().replace("\"", "&quot;") : ""%>"
					data-submission-files="<%=stu.getSubmissionFiles() != null ? stu.getSubmissionFiles() : ""%>">

					<div class="student-profile">
						<div class="student-img">
							<%
							String img = stu.getProfileImage();
							if (img != null && !img.isEmpty()) {
							%>
							<img src="<%=request.getContextPath()%>/<%=img%>"
								 class="profile-avatar">
							<%
							} else {
							%>
							<i class="fas fa-user-graduate"></i>
							<%
							}
							%>
						</div>

						<div class="student-info">
							<h3 class="student-name"><%=stu.getStudentName()%>
								<span class="student-id">(<%=stu.getStudentId()%>)
								</span>
							</h3>
							<div class="student-email"><%=stu.getStudentEmail()%></div>
						</div>
					</div>

					<div class="task-details">
						<div class="task-submission">
							<div class="submission-meta">
								<div class="meta-item">
									<i class="fas fa-calendar-check"></i> Submitted:
									<%=stu.getSubmittedAt() != null ? stu.getSubmittedAt() : "Not Yet"%>
								</div>


								<div class="meta-item status-badge <%=statusClass%>">
									<i
										class="fas <%=statusClass.equals("completed")
		? "fa-check-circle"
		: statusClass.equals("overdue") ? "fa-exclamation-circle" : "fa-clock"%>"></i>
									<%=stu.getCompletionStatus() != null ? stu.getCompletionStatus() : "Pending"%>
								</div>
								<%
								if (stu.isLatest()) {
								%>


								<div class="meta-item latest-badge">
									<i class="fas fa-star"></i> Latest Submission
								</div>
								<%
								}
								%>
							</div>
							<%@ page import="java.net.URLEncoder"%>

							<div class="task-description-container">
								<p>
									<strong>Task Description:</strong>
									<%=stu.getTask_description() != null ? stu.getTask_description() : "No description available"%>
								</p>

								<%
								if (stu.getTaskfile_path() != null && !stu.getTaskfile_path().isEmpty()) {
									String filePath = stu.getTaskfile_path().trim();
									if (!filePath.isEmpty()) {
										String fileName = new java.io.File(filePath).getName();
								%>
								<div class="task-file">
									<a href="<%=request.getContextPath()%>/<%=filePath%>"
										target="_blank"> <i class="fas fa-file"></i> <%=fileName%>
									</a>
								</div>
								<%
								}
								}
								%>

							</div>

							<div class="student-answer">
								<h4>Student's Submission:</h4>
								<%
								boolean hasSubmissionText = stu.getSubmissionText() != null && !stu.getSubmissionText().isEmpty();
								boolean hasSubmissionFiles = stu.getSubmissionFiles() != null && !stu.getSubmissionFiles().isEmpty();

								if (hasSubmissionText || hasSubmissionFiles) {
								%>
								<div class="answer-content">
									<%
									if (hasSubmissionText) {
									%>
									<p><%=stu.getSubmissionText()%></p>
									<%
									}
									%>

									<%
									if (hasSubmissionFiles) {
										String[] files = stu.getSubmissionFiles().split(",");
										for (String f : files) {
											String filePath = f.trim();
											if (!filePath.isEmpty()) {
										String fileName = new java.io.File(filePath).getName();
									%>
									<div class="task-file">
										<a href="<%=request.getContextPath()%>/<%=filePath%>"
											target="_blank"> <i class="fas fa-file"></i> <%=fileName%>
										</a>
									</div>
									<%
									}
									}
									}
									%>
								</div>
								<%
								} else {
								%>
								<div class="answer-content no-submission">
									<p>
										<i class="fas fa-exclamation-triangle"></i> No submission yet.
									</p>
								</div>
								<%
								}
								%>
							</div>


							<%
							boolean submitted = stu.getSubmittedAt() != null;
							%>

							<div class="teacher-marking">
								<h4>Teacher Evaluation:</h4>
								<form action="<%=request.getContextPath()%>/viewTaskandMark"
									method="post">
									<input type="hidden" name="taskId"
										value="<%=taskInfo.getTaskId()%>"> <input
										type="hidden" name="statusId" value="<%=stu.getStatusId()%>">

									<div class="marking-fields">
										<div class="marking-field">
											<label>Score (0-100):</label> <input type="number"
												name="marks" class="score-input" min="0" max="100"
												value="<%=stu.getMarksObtained() != null ? stu.getMarksObtained() : 0%>"
												<%=!submitted ? "disabled" : ""%>>
										</div>
										<div class="marking-field">
											<label>Comments:</label>
											<textarea name="feedback" class="comments-input" rows="2"
												<%=!submitted ? "disabled" : ""%>><%=stu.getFeedback() != null ? stu.getFeedback() : ""%></textarea>
										</div>
										<div class="marking-actions">
											<div class="completion-toggle">
												<label class="toggle-label"> <input type="checkbox"
													name="completionStatus" class="completion-checkbox"
													value="completed"
													<%=!submitted ? "disabled" : ("completed".equalsIgnoreCase(stu.getCompletionStatus()) ? "checked" : "")%>>
													<span class="toggle-slider"></span> <span
													class="toggle-text">Mark as Complete</span>
												</label>
											</div>
											<button type="submit" class="btn btn-sm save-btn"
												data-student-id="<%=stu.getStudentId()%>"
												<%=!submitted ? "disabled" : ""%>>
												<i class="fas fa-save"></i> Marked
											</button>
										</div>
									</div>
								</form>
							</div>


						</div>
					</div>
				</div>
				<%
				}

				}
				%>
			</div>


		</div>
	</div>

	<div class="task-modal" id="reminderModal">
		<div class="modal-content">
			<div class="modal-header">
				<h3>
					Send Reminder to <span id="reminderStudentName"></span>
				</h3>
				<button class="close-modal">&times;</button>
			</div>
			<div class="modal-body">
				<form id="reminderForm">
					<input type="hidden" id="reminderStudentId"> <input
						type="hidden" id="reminderTaskId" value="assignment1">
					<div class="form-group">
						<label for="reminderSubject">Subject *</label> <input type="text"
							id="reminderSubject" required
							placeholder="e.g., Complete Assignment 1">
					</div>
					<div class="form-group">
						<label for="reminderMessage">Message *</label>
						<textarea id="reminderMessage" rows="5" required
							placeholder="Dear [Student], please complete your pending task..."></textarea>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button class="btn btn-secondary close-modal">Cancel</button>
				<button class="btn btn-primary" id="submitReminderBtn">Send
					Reminder</button>
			</div>
		</div>
	</div>

	<script src="${pageContext.request.contextPath}/js/task-tracking.js"></script>
	<script>
window.onload = function() {
    const highlightId = "<%=request.getParameter("highlightStudentId")%>
		";
			if (highlightId) {
				const el = document.querySelector('[data-student-id="'
						+ highlightId + '"]');
				if (el)
					el.scrollIntoView({
						behavior : 'smooth',
						block : 'center'
					});
			}
		};
	</script>

</body>
</html>