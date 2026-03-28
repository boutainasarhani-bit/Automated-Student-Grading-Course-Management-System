package com.studentgrade.util;

public class ValidateForm {
	private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

	public static String validationForm(String fullname, String email, String password, String role, String phone,
			String gender , String department) {
		// Fullname checks
		if (fullname == null || fullname.trim().isEmpty()) {
			return "full_name required .please enter fullname";
		}
		if (fullname.trim().length() <= 3) {
			return "fullname should grater than 3"; 
		}

		if (email == null || email.trim().isEmpty()) {
			return "email is required. please enter a valid email";
		}
		if (!email.matches(EMAIL_PATTERN)) {
			return "email must contain example3@gmail.com (valid format with @ and domain)";
		}

		// Password checks
		if (password == null || password.trim().isEmpty()) {
			return "password can not be empty";
		}
		if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
			return ("Password must contain a special character");
		}
		if (!password.matches(".*\\d.*")) {
			return ("Password must contain at least one number");
		}
		if (!password.matches(".*[a-z].*")) {
			return ("Password must contain at least one lowercase letter");
		}
		if (password.length() < 8) {
			return ("Password must be at least 8 characters");
		}

		// Role checks
		if (role == null || role.trim().isEmpty()) { 
			return ("Role selection is required");
		}

		// Gender checks
		if (gender == null || gender.trim().isEmpty()) {
			return "pls select a gender ";
		}

		// Phone checks 
		if (phone == null || phone.trim().isEmpty()) {
			return "phone number is required. please enter a valid phone number";
		}
		// Add phone format validation
		if (!phone.matches("^[+]?[0-9\\s-]{10,15}$")) {
			return "phone number must be 10-15 digits (e.g., +1234567890)";
		}
		
		
		if(department == null || department.trim().isEmpty()) {
			return "department required";
		}

		return null;
	}
}