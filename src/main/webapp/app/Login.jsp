<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Login</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/login.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
	<%@ include file="/app/loading.jsp"%>

	<div class="login-wrapper">
		<div class="illustration-side">
			<div class="student-illustration">
				<div class="student-icon-container">
					<i class="fas fa-graduation-cap"></i> <i class="fas fa-book-open"></i>
				</div>
			</div>
		</div>

		<div class="form-side">
			<div class="form-content">
				<h1> Login</h1>

				<%
				String error = (String) request.getAttribute("error");

				if (error != null) {
				%>
				<div class="error-banner">
					<%=error%>
				</div>
				<%
				}
				%>

				<%
				String message = request.getParameter("message");

				if ("logout_success".equals(message)) {
				%>
				<div class="message-banner success">Logout successfully</div>
				<%
				}
				%>

				<form action="${pageContext.request.contextPath}/login"
					method="post">
					<div class="input-group">
						<i class="fas fa-user"></i> <input type="email"
							placeholder="Enter your email" name="email">
					</div>

					<div class="input-group">
						<i class="fas fa-lock"></i> <input type="password"
							placeholder="Enter your password" name="password">
					</div>

					<a href="#" class="trouble-link">Having Trouble to login?</a>

					<button type="submit" class="login-btn">Login In</button>

					<div class="divider">
						<span>Sign up with</span>
					</div>

					<p class="register-link">
						Don't have an account? <a
							href="${pageContext.request.contextPath}/Register">Signup Now</a>
					</p>
				</form>
			</div>
		</div>
	</div>
</body>
</html>