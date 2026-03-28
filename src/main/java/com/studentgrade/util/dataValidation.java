package com.studentgrade.util;

public class dataValidation {
	public static String validateFormData(String courseCode, String courseName, String creditsStr, String deptSpecificValue) {
		if (courseCode == null || courseCode.isEmpty() || !courseCode.matches("[A-Za-z0-9\\-]+")) {
			return "Invalid course code! Use format: DEPT-XXX (no spaces/special characters)";
		}

		if (courseName == null || courseName.isEmpty() || courseName.length() > 100) {
			return "Course name is required (max 100 characters)";
		}

		if (creditsStr == null || creditsStr.isEmpty()) {
			return "Credits are required";
		}
		try {
			int credits = Integer.parseInt(creditsStr);
			if (credits < 1 || credits > 10) {
				return "Credits must be between 1 and 10";
			}
		} catch (NumberFormatException e) {
			return "Credits must be a valid number (1-10)";
		}

		if (deptSpecificValue == null || deptSpecificValue.isEmpty()) {
			return "Please select a value for the department-specific field";
		}

		return null;
	}

}
