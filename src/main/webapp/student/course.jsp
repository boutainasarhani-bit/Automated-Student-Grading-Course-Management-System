<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.studentgrade.bean.User, com.studentgrade.bean.Course, com.studentgrade.dao.CourseDao, com.studentgrade.bean.TaskOverviewBean, java.util.List"%>
<%@ page import="com.studentgrade.bean.EnrolledStudentBean"%>

<%
User loggedInUser = (User) session.getAttribute("user");

if (loggedInUser == null || !loggedInUser.getRole().toLowerCase().equals("student")) {

	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;

}

String courseIdParam = request.getParameter("courseId");

if (courseIdParam == null || courseIdParam.trim().isEmpty()) {

	response.sendRedirect(request.getContextPath() + "/student/my-courses.jsp?error=Invalid course ID");
	return;

}

int courseId = Integer.parseInt(courseIdParam);

CourseDao courseDao = new CourseDao();
Course course = courseDao.getCourseById(courseId);
if (course == null) {

	response.sendRedirect(request.getContextPath() + "/student/my-courses.jsp?error=Course not found");
	return;

}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><%=course.getCourseName()%> | Student Course Details</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/course.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/pdf.js/3.9.179/pdf.min.js"></script>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/pdf.js/3.9.179/pdf_viewer.min.css">

</head>
<body data-course-id="<%=courseId%>"
	data-department="<%=course.getDepartment()%>"
	data-semester="<%=course.getSemester()%>"
	data-context="<%=request.getContextPath()%>">
	">
	
	<%@ include file="/app/loading.jsp" %>
	<div class="sidebar">
		<div class="profile-section">
			<div class="profile-img">
				<i class="fas fa-chalkboard-teacher"></i>
			</div>
			<div class="profile-name"><%=loggedInUser.getFullName()%></div>
			<div class="profile-role"><%=loggedInUser.getRole().toUpperCase() %></div>
		</div>

		<ul class="sidebar-nav">
			<li><a 
				href="${pageContext.request.contextPath}/student/dashboard"><i
					class="fas fa-home"></i> <span>Dashboard</span></a></li>

			<li><a
				href="${pageContext.request.contextPath}//student/my-courses"><i
					class="fas fa-book"></i> <span>My Courses</span></a></li>
			<li><a href="${pageContext.request.contextPath}/student/grades"><i
					class="fas fa-graduation-cap"></i> <span>My Grades</span></a></li>

			<li><a href="${pageContext.request.contextPath}/student/profile"><i
					class="fas fa-user-circle"></i> <span>My Profile</span></a></li>
			<li><a href="${pageContext.request.contextPath}/logout"> <i
					class="fas fa-sign-out-alt"></i> <span>Logout</span>
			</a></li>
		</ul>
	</div>

	<div class="main-content">
		<div class="course-header">
			<div class="course-header-left">
				<h1 class="course-title"><%=course.getCourseName()%></h1>
				<div class="course-meta">
					<span class="meta-item"><i class="fas fa-code"></i> <%=course.getCourseCode()%></span>
					<span class="meta-item"><i class="fas fa-building"></i> <%=course.getDepartment()%></span>
					<span class="meta-item"><i class="fas fa-graduation-cap"></i>
						<%=course.getCredits()%> Credits</span> <span class="meta-item"><i
						class="fas fa-calendar"></i> <%=course.getSemester()%></span>
				</div>
			</div>




		</div>

		<%
		String successMsg = request.getParameter("success");
		String errorMsg = request.getParameter("error");
		%>
		<%
		if (successMsg != null) {
		%>
		<div class="alert alert-success">
			<i class="fas fa-check-circle"></i>
			<%=successMsg%>
		</div>
		<%
		}
		%>
		<%
		if (errorMsg != null) {
		%>
		<div class="alert alert-error">
			<i class="fas fa-exclamation-circle"></i>
			<%=errorMsg%>
		</div>
		<%
		}
		%>
		<%
		List<EnrolledStudentBean> students = (List<EnrolledStudentBean>) request.getAttribute("students");
		%>
		<div class="tabs-container">



			<button class="tab-btn active" data-tab="slide">
				<i class="fas fa-book"></i> Uploaded Rescources
			</button>

			<button class="tab-btn" data-tab="task">
				<i class="fas fa-tasks"></i> View Tasks
			</button>



		</div>







		<div class="tab-content active" id="slide-tab">
			<div class="empty-state" id="resourcesEmptyState">
				<i class="fas fa-book"></i>
				<h3>No Resources Uploaded</h3>
				<p>Upload course materials for this course display here.</p>
			</div>

			<table class="resource-table" id="resourcesTable"
				style="display: none;">
				<thead>
					<tr>
						<th>Resource Name</th>
						<th>Type</th>
						<th>Description</th>
						<th>Upload Date</th>
						<th>Slide Management</th>
					</tr>
				</thead>
				<tbody id="slideTableBody">
				</tbody>
			</table>

			<div class="modal" id="slidePreviewModal">
				<div class="modal-content">
					<div class="modal-header">
						<h3 id="slidePreviewTitle">Slide Preview</h3>
						<button class="close-modal" onclick="closeSlidePreview()">&times;</button>
					</div>
					<div class="modal-body" id="slidePreviewBody"></div>
					<div class="modal-footer">
						<button class="btn-primary" onclick="closeSlidePreview()">Close</button>
					</div>
				</div>
			</div>

			<div class="modal" id="slideEditModal">
				<div class="modal-content">
					<div class="modal-header">
						<h3>Edit Resource</h3>
						<button class="close-modal" onclick="closeEditModal()">&times;</button>
					</div>
					<div class="modal-body">
						<input type="hidden" id="editResourceId">
						<div class="form-group">
							<label for="editResourceName">Resource Name</label> <input
								type="text" id="editResourceName">
						</div>
						<div class="form-group">
							<label for="editResourceDescription">Description</label>
							<textarea id="editResourceDescription"></textarea>
						</div>
					</div>
					<div class="modal-footer">
						<button class="btn-cancel" onclick="closeEditModal()">Cancel</button>
						<button class="btn-primary" onclick="saveResourceEdit()">Save
							Changes</button>
					</div>
				</div>
			</div>
		</div>


		<div class="tab-content" id="tasks-tab">
			<h3>Add Tasks</h3>

			<div id="taskMessage"></div>

			<form id="addTaskForm" method="post" enctype="multipart/form-data">
				<input type="hidden" name="courseId" value="<%=courseId%>">
				<input type="hidden" name="action" value="addTask">

				<div class="form-group">
					<label>Task Title </label> <input type="text" name="taskTitle"
						required>
				</div>

				<div class="form-group">
					<label>Task Description</label>
					<textarea name="taskDescription"></textarea>
				</div>

				<div class="form-group">
					<label>Deadline </label> <input type="datetime-local"
						name="deadline" required>
				</div>

				<div class="form-group">
					<label>Task Type </label> <select name="taskType" required>
						<option value="">Select Type</option>
						<option value="assignment">Assignment</option>
						<option value="quiz">Quiz</option>
						<option value="project">Project</option>
						<option value="other">Other</option>
					</select>
				</div>

				<div class="form-group">
					<label>Upload File (PDF/DOC)</label> <input type="file"
						name="taskFile" accept=".pdf,.doc,.docx">
				</div>

				<div class="modal-footer">
					<button type="button" class="btn-cancel"
						onclick="closeModal('addTaskModal')">Cancel</button>
					<button type="submit" class="btn-primary">Create Task</button>
				</div>
			</form>
		</div>




		<div class="tab-content" id="task-tab">
			<%
			List<TaskOverviewBean> tasks = (List<TaskOverviewBean>) request.getAttribute("tasks");
			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
			%>

			<%
			if (tasks == null || tasks.isEmpty()) {
			%>
			<div class="empty-state" id="taskEmptyState">
				<i class="fas fa-tasks"></i>
				<h3>No Tasks Assigned</h3>
				<p>There are currently no tasks assigned for this course.</p>
			</div>
			<%
			} else {
			%>
			<div id="taskList">
				<%
				for (TaskOverviewBean task : tasks) {
					String iconClass = "fa-tasks";
					switch (task.getTaskType()) {
						case "assignment" :
					iconClass = "fa-file-alt";
					break;
						case "project" :
					iconClass = "fa-project-diagram";
					break;
						case "quiz" :
					iconClass = "fa-question-circle";
					break;
						case "other" :
					iconClass = "fa-tasks";
					break;
					}
				%>



				<div class="task-item">
					<a class="task-item-link"
						href="${pageContext.request.contextPath}/student/student-task?taskId=<%=task.getTaskId()%>">

						<div class="tittle">
							<i class="fas <%=iconClass%>"></i>
							<div>
								<p class="type-name"><%=task.getTaskType()%></p>
								<span class="share-date"> <%=task.getUpdatedAt() != null ? sdf.format(task.getUpdatedAt()) : "N/A"%>
								</span>
							</div>
						</div> <strong><%=task.getTaskTitle()%></strong> <span><strong>Deadline:</strong> <%=task.getDeadline() != null ? sdf.format(task.getDeadline()) : "N/A"%>
					</span>
					</a>
				</div>

				<%
				}
				%>
			</div>
			<%
			}
			%>
		</div>

		<div class="tab-content" id="reminders-tab">
			<div class="coming-soon">
				<i class="fas fa-bell"></i>
				<h3>Reminders Feature Coming Soon</h3>
				<p>We're working on adding reminder functionality for your
					students.</p>
			</div>
		</div>


		<div class="tab-content" id="uploaded-tab">
			<div class="coming-soon">
				<i class="fas fa-bell"></i>
				<h3>Upload Rescource</h3>
				<p>upload ppt/slide/word doc/link dosplay here</p>
			</div>
		</div>
	</div>









	<div class="modal" id="editCourseModal">
		<div class="modal-content">
			<div class="modal-header">
				<h3>Edit Course Details</h3>
				<button class="close-modal">&times;</button>
			</div>
			<div class="modal-body">
				<p>Edit course functionality coming soon!</p>
			</div>
			<div class="modal-footer">
				<button class="btn-cancel" onclick="closeModal('editCourseModal')">Cancel</button>
				<button class="btn-primary" disabled>Save Changes</button>
			</div>
		</div>
	</div>







	<script src="${pageContext.request.contextPath}/js/course-student.js"></script>




	<script>
    window.contextPath = '<%=request.getContextPath()%>';
</script>
	<script>
    const COURSE_ID = <%=courseId%>;
    const DEPARTMENT = "<%=course.getDepartment()%>";
    const SEMESTER = "<%=course.getSemester()%>";
    console.log("DEBUG JS FIXED: ", COURSE_ID, DEPARTMENT, SEMESTER);
   // loadEnrolledStudents(COURSE_ID, DEPARTMENT, SEMESTER);

    document.addEventListener('DOMContentLoaded', () => {
        loadCourseResources(COURSE_ID);
    });
</script>




</body>
</html>