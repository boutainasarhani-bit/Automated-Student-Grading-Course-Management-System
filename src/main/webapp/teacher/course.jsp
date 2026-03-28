<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.studentgrade.bean.User, com.studentgrade.bean.Course, com.studentgrade.dao.CourseDao, com.studentgrade.bean.TaskOverviewBean, java.util.List"%>
<%@ page import="com.studentgrade.bean.EnrolledStudentBean"%>

<%
User loggedInUser = (User) session.getAttribute("user");

if (loggedInUser == null || !loggedInUser.getRole().toLowerCase().equals("teacher")) {

	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;

}

String courseIdParam = request.getParameter("courseId");

if (courseIdParam == null || courseIdParam.trim().isEmpty()) {

	response.sendRedirect(request.getContextPath() + "/teacher/my-courses.jsp?error=Invalid course ID");
	return;

}

int courseId = Integer.parseInt(courseIdParam);

CourseDao courseDao = new CourseDao();
Course course = courseDao.getCourseById(courseId); 
if (course == null) {

	response.sendRedirect(request.getContextPath() + "/teacher/my-courses.jsp?error=Course not found");
	return;

}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><%=course.getCourseName()%> | Course Details</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/course.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body data-context="${pageContext.request.contextPath}">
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

			<div class="course-header-actions">
				<button type="button" class="btn-edit-course"
					onclick="window.location.href='<%=request.getContextPath()%>/add-course'">
					<i class="fas fa-plus"></i> Add Course
				</button>

				<button type="button" class="btn-delete-course"
					onclick="deleteCourse(<%=courseId%>, '<%=course.getCourseCode()%>')">
					<i class="fas fa-trash"></i> Delete Course
				</button>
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
			<button class="tab-btn active" data-tab="enrollment">
				<i class="fas fa-users"></i> Student Enrollment (<span
					id="studentCount"><%=(students != null) ? students.size() : 0%></span>
				/35)
			</button>
			<button class="tab-btn" data-tab="resources">
				<i class="fas fa-file-alt"></i> Course Resources
			</button>
			<button class="tab-btn" data-tab="tasks">
				<i class="fas fa-tasks"></i> Tasks 
			</button>
			<button class="tab-btn" data-tab="reminders" disabled>
				<i class="fas fa-bell"></i> Reminders(Coming Soon)
			</button>
			<button class="tab-btn" data-tab="slide">
				<i class="fas fa-book"></i> Uploaded Rescources
			</button>
			
				<button class="tab-btn" data-tab="task">
				<i class="fas fa-tasks"></i> View Tasks
			</button>

		

		</div>

		<div class="tab-content active" id="enrollment-tab">
			<div class="enrollment-actions">
				<button class="btn-primary" id="addStudentBtn">
					<i class="fas fa-user-plus"></i> Add Single Student
				</button>
				<button class="tab-btn btn-primary" data-tab="task">
				<i class="fas fa-tasks"></i> View Tasks
			</button>
			</div>



			<div class="student-list-container">
				<div class="search-box">
					<i class="fas fa-search"></i> <input type="text" id="studentSearch"
						placeholder="Search students by name/ID/email...">
				</div>



				<div class="empty-state" id="enrollmentEmptyState"
					style="<%=(students == null || students.isEmpty()) ? "" : "display:none;"%>">
					<i class="fas fa-users"></i>
					<h3>No Students Enrolled</h3>
					<p>Add students to start managing this course.</p>
				</div>

				<div class="student-table-wrapper" id="studentTableWrapper"
					style="<%=(students != null && !students.isEmpty()) ? "" : "display:none;"%>">
					<table class="student-table">
						<thead>
							<tr>
								<th>Student ID</th>
								<th>Full Name</th>
								<th>Email</th>
								<th>Gender</th>
								<th>Enrollment Date</th>
								<th>Status</th>
							</tr>
						</thead>
						<tbody id="studentTableBody">
							<%
							if (students != null && !students.isEmpty()) {
								for (EnrolledStudentBean enrolled : students) {
									User student = enrolled.getUser();
							%>
							<tr>
								<td><%=student.getUserId()%></td>
								<td><%=student.getFullName()%></td>
								<td><%=student.getEmail()%></td>
								<td><%=student.getGender()%></td>
								<td><%=enrolled.getEnrollmentDate()%></td>
								<td><%=enrolled.getStatus()%></td>
							</tr>
							<%
							}
							}
							%>
						</tbody>
					</table>
				</div>

			</div>

		</div>

		<div class="tab-content" id="resources-tab">


			<form id="resourceForm" enctype="multipart/form-data" method="post">
				<input type="hidden" name="action" value="uploadResource"> <input
					type="hidden" name="courseId" value="<%=courseId%>"> <input
					type="hidden" name="teacherId"
					value="<%=loggedInUser.getUserId()%>">

				<div class="form-group">
					<label for="resourceName">Resource Name *</label> <input
						type="text" name="resourceName" id="resourceName" required>
				</div>

				<div class="form-group">
					<label for="resourceType">Resource Type *</label> <select
						name="resourceType" id="resourceType" required>
						<option value="">Select Type</option>
						<option value="pdf">PDF Document</option>
						<option value="ppt">PowerPoint Slide</option>
						<option value="video">Video File</option>
						<option value="link">Web Link</option>
						<option value="docx">Word Document</option>
					</select>
				</div>

				<div class="form-group" id="fileUploadGroup">
					<label for="resourceFile">Upload File *</label> <input type="file"
						name="resourceFile" id="resourceFile"
						accept=".pdf,.ppt,.pptx,.mp4,.mov,.docx">
				</div>

				<div class="form-group" id="linkInputGroup" style="display: none;">
					<label for="resourceLink">Web Link *</label> <input type="url"
						name="resourceLink" id="resourceLink">
				</div>

				<div class="form-group">
					<label for="resourceDescription">Description</label>
					<textarea name="description" id="resourceDescription"></textarea>
				</div>

				<button class="btn-primary">
					<i class="fas fa-upload"></i> Upload Resource
				</button>
			</form>


		</div>




		<div class="tab-content" id="slide-tab">
			<div class="empty-state" id="resourcesEmptyState">
				<i class="fas fa-book"></i>
				<h3>No Resources Uploaded</h3>
				<p>Upload course materials to start managing them.</p>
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
						href="${pageContext.request.contextPath}/viewTaskandMark?taskId=<%=task.getTaskId()%>">

						<div class="tittle">

							<i class="fas <%=iconClass%>"></i>
							<div>
								<p class="type-name"><%=task.getTaskType()%></p>
								<span class="share-date"><%=task.getUpdatedAt() != null ? sdf.format(task.getUpdatedAt()) : "N/A"%></span>
							</div>
						</div> <strong><%=task.getTaskTitle()%></strong> <span><strong>completed</strong>
							<%=task.getCompletedStudents()%>/<%=task.getTotalStudents()%>
							Studnet</span> <span><strong>Deadline:</strong> <%=task.getDeadline() != null ? sdf.format(task.getDeadline()) : "N/A"%></span>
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






	<div class="modal" id="addStudentModal"
		data-course-id="${course.getId()}">
		<div class="modal-content">
			<div class="modal-header">
				<h3>Add Student to Course</h3>
				<button class="close-modal">&times;</button>
			</div>
			<div class="modal-body">
				<div class="form-group">
					<label for="studentSearchInput">Search by Student ID/Email
						*</label> <input type="text" id="studentSearchInput"
						placeholder="Enter student ID or email" required> <input
						type="hidden" id="teacherId" value="<%=loggedInUser.getUserId()%>">
					<input type="hidden" id="courseId"
						value="<%=course.getCourseId()%>">
				</div>
				<div id="studentSearchResults"
					style="margin-top: 16px; display: none;">
				</div>
			</div>

			<div class="modal-footer">
				<button class="btn-cancel" onclick="closeModal('addStudentModal')">Cancel</button>
				<button class="btn-primary" id="confirmAddStudentBtn" disabled>Add
					Student</button>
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







	<script src="${pageContext.request.contextPath}/js/course.js"></script>




	<script>
    window.contextPath = '<%=request.getContextPath()%>';
</script>
	<script>
    const COURSE_ID = <%=courseId%>;
    const DEPARTMENT = "<%=course.getDepartment()%>";
    const SEMESTER = "<%=course.getSemester()%>";
    console.log("DEBUG JS FIXED: ", COURSE_ID, DEPARTMENT, SEMESTER);
    loadEnrolledStudents(COURSE_ID, DEPARTMENT, SEMESTER);
</script>



</body>
</html>