<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.studentgrade.bean.User, com.studentgrade.bean.Course, java.util.List"%>
<%
User loggedInUser = (User) session.getAttribute("user");
if (loggedInUser == null || !loggedInUser.getRole().toLowerCase().equals("teacher")) {
	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;
}

List<Course> teacherCourses = (List<Course>) request.getAttribute("teacherCourses");

String successMsg = request.getParameter("success");
String errorMsg = request.getAttribute("error") != null
		? (String) request.getAttribute("error")
		: request.getParameter("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>My Courses | Teacher Portal</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/mycourse.css">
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
			<li><a href="${pageContext.request.contextPath}/add-course"><i
					class="fas fa-plus-circle"></i> <span>Add Course</span></a></li>
			<li><a class="active" href="${pageContext.request.contextPath}/courseDetails"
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
			<div class="title">My Courses</div>
			<div class="actions">
				<a href="${pageContext.request.contextPath}/add-course"
					class="btn-add-course"><i class="fas fa-plus"></i> Add New
					Course</a>
			</div>
		</div>

		<%
		if (successMsg != null) {
		%>
		<div class="alert alert-success">
			<i class="fas fa-check-circle"></i>
			<%=successMsg%></div>
		<%
		}
		if (errorMsg != null) {
		%>
		<div class="alert alert-error">
			<i class="fas fa-exclamation-circle"></i>
			<%=errorMsg%></div>
		<%
		}
		%>

		<div class="courses-container">
			<%
			if (teacherCourses == null || teacherCourses.isEmpty()) {
			%>
			<div class="empty-state">
				<i class="fas fa-book-open"></i>
				<h3>No Courses Found</h3>
				<p>You haven't created any courses yet. Click "Add New Course"
					to get started.</p>
				<a href="${pageContext.request.contextPath}/add-course"
					class="btn-primary">Add Your First Course</a>
			</div>
			<%
			} else {
			%>
			<div class="filter-section">
				<div class="search-box">
					<i class="fas fa-search"></i> <input type="text"
						placeholder="Search courses by name/code/department..."
						id="courseSearch">
				</div>
				<div class="filter-dropdown">
					<label for="deptFilter">Filter by Department:</label> <select
						id="deptFilter">
						<option value="all">All Departments</option>
						<%
						java.util.Set<String> depts = new java.util.HashSet<>();
						for (Course c : teacherCourses) {
							depts.add(c.getDepartment());
						}
						for (String dept : depts) {
						%>
						<option value="<%=dept%>"><%=dept%></option>
						<%
						}
						%>
					</select>
				</div>
			</div>

			<div class="courses-grid" id="coursesGrid">
				<%
				for (Course course : teacherCourses) {
				%>
				<div class="course-card"
					data-course-code="<%=course.getCourseCode()%>"
					data-course-name="<%=course.getCourseName()%>"
					data-department="<%=course.getDepartment()%>">
					<div class="course-card-img">
						<div class="course-card-img">
							<%
							String courseImage = course.getCourseImage();
							%>
							<%
							if (courseImage != null && !courseImage.isEmpty()) {
							%>
							<img src="<%=request.getContextPath() + "/" + courseImage%>"
								alt="<%=course.getCourseName()%> cover image"
								onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
							<%
							}
							%>
							<div class="no-image"
								style="display: <%=(courseImage == null || courseImage.isEmpty()) ? "flex" : "none"%>;">
								<i class="fas fa-book"></i>
							</div>
							<span class="course-code-badge"><%=course.getCourseCode()%></span>
						</div>




						<span class="course-code-badge"><%=course.getCourseCode()%></span>
					</div>

					<div class="course-card-content">
						<h3 class="course-name"><%=course.getCourseName()%></h3>
						<p class="course-department">
							<i class="fas fa-building"></i>
							<%=course.getDepartment()%></p>
						<div class="course-meta">
							<span class="meta-item"><i class="fas fa-graduation-cap"></i>
								<%=course.getCredits()%> Credits</span> <span class="meta-item"><i
								class="fas fa-calendar"></i> <%=course.getSemester()%></span> <span
								class="meta-item"><i class="fas fa-clock"></i> <%=course.getCourseDuration()%></span>
						</div>
						<p class="course-specialization">
							<strong><%=course.getDeptSpecificLabel()%>:</strong>
							<%=course.getDeptSpecificValue()%></p>
					</div>

					<div class="course-card-actions">
						<a
							href="${pageContext.request.contextPath}/resource?action=getEnrolledStudents&courseId=<%=course.getCourseId()%>"
							class="btn-card-primary"><i class="fas fa-eye"></i> View
							Details</a>
					</div>
				</div>
				<%
				}
				%>
			</div>
			<%
			}
			%>
		</div>
	</div>

	<div id="deleteModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3>Delete Course</h3>
				<button class="close-modal" onclick="closeDeleteModal()">&times;</button>
			</div>
			<div class="modal-body">
				<p>
					Are you sure you want to delete <strong id="deleteCourseCode"></strong>?
					This action cannot be undone.
				</p>
			</div>
			<div class="modal-footer">
				<button class="btn-cancel" onclick="closeDeleteModal()">Cancel</button>
				<a href="#" id="deleteCourseLink" class="btn-delete-confirm">Delete</a>
			</div>
		</div>
	</div>

	<script>
document.addEventListener('DOMContentLoaded', function() {
    const searchInput = document.getElementById('courseSearch');
    const deptFilter = document.getElementById('deptFilter');
    const courseCards = document.querySelectorAll('.course-card');

    function filterCourses() {
        const searchTerm = searchInput.value.toLowerCase().trim();
        const selectedDept = deptFilter.value.toLowerCase();

        courseCards.forEach(card => {
            const courseCode = card.dataset.courseCode.toLowerCase();
            const courseName = card.dataset.courseName.toLowerCase();
            const department = card.dataset.department.toLowerCase();
            const matchesSearch = courseCode.includes(searchTerm) || courseName.includes(searchTerm) || department.includes(searchTerm);
            const matchesDept = selectedDept === 'all' || department === selectedDept;
            card.style.display = (matchesSearch && matchesDept) ? 'block' : 'none';
        });
    }

    searchInput.addEventListener('input', filterCourses);
    deptFilter.addEventListener('change', filterCourses);

    const deleteModal = document.getElementById('deleteModal');
    const deleteCourseCode = document.getElementById('deleteCourseCode');
    const deleteCourseLink = document.getElementById('deleteCourseLink');

    window.deleteCourse = function(courseId, courseCode) {
        deleteCourseCode.textContent = courseCode;
        deleteCourseLink.href = `${pageContext.request.contextPath}/teacher/deleteCourse?courseId=${courseId}`;
        deleteModal.style.display = 'flex';
    };

    window.closeDeleteModal = function() {
        deleteModal.style.display = 'none';
    };

    window.addEventListener('click', function(e) {
        if (e.target === deleteModal) closeDeleteModal();
    });
});
</script>
</body>
</html>
