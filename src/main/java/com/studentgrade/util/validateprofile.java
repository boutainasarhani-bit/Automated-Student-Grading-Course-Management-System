package com.studentgrade.util;


public class validateprofile {
	private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

	
	public static String validateProfileUpdate(String fullname, String email, String phone) {

	    if (fullname == null || fullname.trim().isEmpty()) {
	        return "Full name is required";
	    }
	    if (fullname.trim().length() <= 3) {
	        return "Full name must be greater than 3 characters";
	    }

	    if (email == null || email.trim().isEmpty()) {
	        return "Email is required";
	    }
	    if (!email.matches(EMAIL_PATTERN)) {
	        return "Invalid email format";
	    }

	    if (phone == null || phone.trim().isEmpty()) {
	        return "Phone number is required";
	    }
	    if (!phone.matches("^[+]?[0-9\\s-]{10,15}$")) {
	        return "Phone number must be 10–15 digits";
	    }

	    return null;
	}
	
	
	
	
	
    public static String validateChangePassword(
            String currentPassword,
            String newPassword,
            String confirmPassword) {

        if (currentPassword == null || currentPassword.isEmpty()) {
            return "Current password is required";
        }

        if (newPassword == null || newPassword.length() < 8) {
            return "New password must be at least 8 characters";
        }

        if (!newPassword.matches(".*\\d.*")) {
            return "Password must contain at least one number";
        }

        if (!newPassword.matches(".*[!@#$%^&*()].*")) {
            return "Password must contain a special character";
        }

        if (!newPassword.equals(confirmPassword)) {
            return "Passwords do not match";
        }

        return null;
    }


}
