<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student Registration</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/register.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
	<%@ include file="/app/loading.jsp" %>

	<div class="register-wrapper">
		<div class="illustration-side">
			<div class="student-illustration">
				<div class="student-icon-container">
					<i class="fas fa-graduation-cap"></i> 
					<i class="fas fa-book-open"></i>
				</div>
			</div>
		</div>

		<div class="form-side">
			<div class="form-content">
				<h1>Create Account</h1>
				<%
				String error = (String) request.getAttribute("error");

				if (error != null) {
				%>
				<div class="error-banner">
					<%=error%></div>
				<%
				}
				%>
				<form action="${pageContext.request.contextPath}/Register"
					method="POST">
					<div class="holder">
						<div class="input-wrapper">

							<div class="input-group">
								<i class="fas fa-user"></i> <input type="text" name="fullname"
									placeholder="Enter your full name">
							</div>

							<div class="input-group">
								<i class="fas fa-envelope"></i> <input type="email" name="email"
									placeholder="Enter your email address">
							</div>

							<div class="input-group">
								<i class="fas fa-venus-mars"></i> <select id="gender"
									name="gender">
									<option value="" disabled selected>Select your gender</option>
									<option value="male">Male</option>
									<option value="female">Female</option>
									<option value="other">Other</option>
								</select>
							</div>

							<div class="input-group">
								<i class="fas fa-user-tag"></i> <select id="role" name="role">
									<option value="" disabled selected>Select your role</option>
									<option value="student">Student</option>
									<option value="teacher">Teacher</option>
									<option value="admin">Admin</option>
								</select>
							</div>



							<div class="input-group">
								<i class="fas fa-user-tag"></i> <select id="department"
									name="department" required>
									<option value="" disabled selected>Select your
										department</option>
									<option value="Information Engineering">Information
										Engineering</option>
									<option value="Artificial Intelligence (AI)">Artificial
										Intelligence (AI)</option>
									<option value="Science">Science</option>
									<option value="Music">Music</option>
									<option value="Mathematics">Mathematics</option>
									<option value="Physics">Physics</option>
									<option value="Computer Science">Computer Science</option>
								</select>
							</div>


							<!-- Phone Number Input (with icon) -->
							<div class="input-group">
								<i class="fas fa-phone"></i> <input type="tel" name="phone"
									placeholder="Enter your phone number">
							</div>

							<!-- Password Input (with icon) -->
							<div class="input-group">
								<i class="fas fa-lock"></i> <input type="password"
									name="password" placeholder="Create a strong password">
							</div>

						</div>
						<button type="submit" class="register-btn">Register</button>




						<p class="login-link">
							Already have an account? <a
								href="${pageContext.request.contextPath}/app/Login.jsp">Login
								Now</a>
						</p>
					</div>
				</form>
			</div>
		</div>
	</div>
</body>
</html>