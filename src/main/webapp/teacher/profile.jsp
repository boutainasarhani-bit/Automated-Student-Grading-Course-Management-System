<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page
	import="com.studentgrade.bean.User,  com.studentgrade.bean.Course, com.studentgrade.dao.CourseDao, java.util.List"%>

<%
User loggedInUser = (User) session.getAttribute("user");
if (loggedInUser == null || !"teacher".equalsIgnoreCase(loggedInUser.getRole())) {
	response.sendRedirect(request.getContextPath() + "/app/Login.jsp");
	return;
}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Teacher Profile</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/course.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/profile.css">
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
			<div class="profile-namein"><%=loggedInUser.getFullName()%></div>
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
			<li><a href="${pageContext.request.contextPath}/gradesview"><i
					class="fas fa-graduation-cap"></i> <span>View Grades</span></a></li>

			<li><a class="active" href="${pageContext.request.contextPath}/My-profile"><i
					class="fas fa-user-circle"></i> <span>My Profile</span></a></li>
			<li><a href="${pageContext.request.contextPath}/logout"> <i
					class="fas fa-sign-out-alt"></i> <span>Logout</span>
			</a></li>
		</ul>
	</div>

	<div class="main-content">
		<div class="profile-header">
			<div class="profile-header-left">
				<div class="profile-avatar">
						<%
							String img = loggedInUser.getProfileImage();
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

					<form id="avatarForm"
						action="<%=request.getContextPath()%>/My-profile" method="post"
						enctype="multipart/form-data" style="display: none;">
						<input type="file" id="profileImageInput" name="profileImage"
							accept="image/*"
							onchange="document.getElementById('avatarForm').submit();" /> <input
							type="hidden" name="action" value="updateProfileImage">
					</form>

					<button class="edit-avatar-btn" type="button"
						onclick="document.getElementById('profileImageInput').click();">
						<i class="fas fa-camera"></i>
					</button>
				</div>


				<div class="profile-basic-info">
					<h1 class="profile-name"><%=loggedInUser.getFullName()%></h1>
					<div class="profile-designation"><%=loggedInUser.getRole()%>
						|
						<%=loggedInUser.getDepartment()%></div>
					<div class="profile-join-date">
						<i class="fas fa-calendar"></i>
						<%=loggedInUser.getCreate_at()%>
					</div>
				</div>
			</div>
			<div class="profile-header-actions">
				<button class="btn-primary edit-profile-btn"
					onclick="openEditProfileModal()">
					<i class="fas fa-edit"></i> Edit Profile
				</button>
				<button class="btn-cancel change-password-btn">
					<i class="fas fa-lock"></i> Change Password
				</button>
			</div>
		</div>


		<div class="tabs-container">
			<button class="tab-btn active" data-tab="personal-info">
				<i class="fas fa-id-card"></i> Personal Information
			</button>
			<button class="tab-btn" data-tab="teaching">
				<i class="fas fa-chalkboard"></i> Teaching Details
			</button>
		</div>


		<%
		if (request.getAttribute("message") != null) {
		%>
		<div class="alert alert-success" style="margin-top: 10px;">
			<i class="fas fa-check-circle"></i>
			<%=request.getAttribute("message")%>
		</div>
		<%
		}
		%>

		<%
		if (request.getAttribute("error") != null) {
		%>
		<div class="alert alert-error" style="margin-top: 10px;">
			<i class="fas fa-exclamation-circle"></i>
			<%=request.getAttribute("error")%>
		</div>
		<%
		}
		%>


		<!-- Personal Info Tab -->
		<div class="tab-content active" id="personal-info">
			<div class="profile-card">
				<div class="profile-card-header">
					<h3>Personal Details</h3>
				</div>
				<div class="profile-card-body">
					<div class="profile-info-grid">
						<div class="profile-info-item">
							<label>User ID</label> <span class="info-value"><%=loggedInUser.getUserId()%></span>

						</div>
						<div class="profile-info-item">
							<label>Full Name</label> <span class="info-value"><%=loggedInUser.getFullName()%></span>

						</div>
						<div class="profile-info-item">
							<label>Email Address</label> <span class="info-value"><%=loggedInUser.getEmail()%></span>

						</div>
						<div class="profile-info-item">
							<label>Phone Number</label> <span class="info-value"><%=loggedInUser.getPhoneNumber()%></span>

						</div>
						<div class="profile-info-item">
							<label>Gender</label> <span class="info-value"><%=loggedInUser.getGender()%></span>
						</div>
						<div class="profile-info-item">
							<label>Department</label> <span class="info-value"><%=loggedInUser.getDepartment()%></span>

						</div>
						<div class="profile-info-item">
							<label>Designation</label> <span class="info-value"><%=loggedInUser.getRole()%></span>
						</div>
						<div class="profile-info-item">
							<label>Joining Date</label> <span class="info-value"><%=loggedInUser.getCreate_at()%></span>
						</div>
					</div>
				</div>
			</div>
		</div>

		<!-- Teaching Details Tab -->
		<div class="tab-content" id="teaching">
			<div class="profile-card">
				<div class="profile-card-header">
					<h3>Courses Currently Teaching</h3>
				</div>
				<div class="profile-card-body">
					<ul class="courses-list">
						<%
						for (Course course : (List<Course>) request.getAttribute("teacherCourses")) {
						%>
						<li><i class="fas fa-graduation-cap"></i> <span><%=course.getCourseCode()%>
								- <%=course.getCourseName()%></span> <a
							href="${pageContext.request.contextPath}/resource?action=getEnrolledStudents&courseId=<%=course.getCourseId()%>"
							class="view-course-btn"> <i class="fas fa-eye"></i> View
								Details
						</a></li>
						<%
						}
						%>
					</ul>

				</div>
			</div>
		</div>


	</div>

	<!-- Edit Profile Modal -->
	<div class="modal" id="editProfileModal" style="display: none;">
		<div class="modal-content">
			<div class="modal-header">
				<h3>Edit Profile Information</h3>
				<button class="close-modal" onclick="closeEditProfileModal()">&times;</button>
			</div>
			<div class="modal-body">

				<form action="${pageContext.request.contextPath}/My-profile"
					method="post" id="editProfileForm">

					<input type="hidden" name="action" value="updateProfile">


					<div class="form-group">
						<label for="fullName">Full Name</label> <input type="text"
							id="fullName" name="fullName"
							value="<%=loggedInUser.getFullName()%>" required>
					</div>

					<div class="form-group">
						<label for="email">Email Address</label> <input type="email"
							id="email" name="email" value="<%=loggedInUser.getEmail()%>"
							required>
					</div>

					<div class="form-group">
						<label for="phoneNumber">Phone Number</label> <input type="tel"
							id="phoneNumber" name="phoneNumber"
							value="<%=loggedInUser.getPhoneNumber()%>">
					</div>



				</form>
			</div>
			<div class="modal-footer">
				<button class="btn-cancel" onclick="closeEditProfileModal()">Cancel</button>
				<button class="btn-primary"
					onclick="document.getElementById('editProfileForm').submit()">Save
					Changes</button>
			</div>
		</div>
	</div>

	<!-- Change Password Modal -->
	<div class="modal" id="changePasswordModal" style="display: none;">
		<div class="modal-content">
			<div class="modal-header">
				<h3>Change Password</h3>
				<button class="close-modal" onclick="closeChangePasswordModal()">&times;</button>
			</div>
			<div class="modal-body">
				<form id="changePasswordForm" method="post"
					action="${pageContext.request.contextPath}/My-profile">
					<input type="hidden" name="action" value="changePassword">


					<div class="form-group">
						<label for="currentPassword">Current Password </label> <input
							type="password" id="currentPassword" name="currentPassword"
							required>
					</div>

					<div class="form-group">
						<label for="newPassword">New Password </label> <input
							type="password" id="newPassword" name="newPassword" minlength="8"
							required>
					</div>

					<div class="form-group">
						<label for="confirmPassword">Confirm New Password </label> <input
							type="password" id="confirmPassword" name="confirmPassword"
							minlength="8" required>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button class="btn-cancel" onclick="closeChangePasswordModal()">Cancel</button>
				<button class="btn-primary"
					onclick="document.getElementById('changePasswordForm').submit()">Update
					Password</button>
			</div>
		</div>
	</div>

	<script>
        // Tab Switching
        document.querySelectorAll('.tab-btn').forEach(button => {
            button.addEventListener('click', () => {
                document.querySelectorAll('.tab-btn').forEach(btn => btn.classList.remove('active'));
                document.querySelectorAll('.tab-content').forEach(content => content.classList.remove('active'));
                button.classList.add('active');
                const tabId = button.getAttribute('data-tab');
                document.getElementById(tabId).classList.add('active');
            });
        });

        // Modal Functions
        function openEditProfileModal() {
            document.getElementById('editProfileModal').style.display = 'flex';
        }

        function closeEditProfileModal() {
            document.getElementById('editProfileModal').style.display = 'none';
        }

        function openChangePasswordModal() {
            document.getElementById('changePasswordModal').style.display = 'flex';
        }

        function closeChangePasswordModal() {
            document.getElementById('changePasswordModal').style.display = 'none';
        }

        // Change Password Button Click
        document.querySelector('.change-password-btn').addEventListener('click', openChangePasswordModal);

        // Close modals when clicking outside
        window.addEventListener('click', (e) => {
            if (e.target.classList.contains('modal')) {
                e.target.style.display = 'none';
            }
        });
    </script>
</body>
</html>