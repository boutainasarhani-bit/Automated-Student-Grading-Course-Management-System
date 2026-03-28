package com.studentgrade.bean;

public class EnrolledStudentBean {
	private int studentId;
	private String fullName;
	private String email;
	
	private String enrollmentDate;
	private String status;

	// Constructor
	public EnrolledStudentBean(int studentId, String fullName, String email, User user, String enrollmentDate, String status) {
		this.studentId = studentId;
		this.fullName = fullName;
		this.email = email;
		this.user = user;
		this.enrollmentDate = enrollmentDate;
		this.status = status;
	}

	// Getters
	public int getStudentId() {
		return studentId;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	


	public String getEnrollmentDate() {
		return enrollmentDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setEnrollmentDate(String enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
	private User user;

	
	public User getUser() {
	
		return user;
	
	}

	
	public void setUser(User user) {
	
		this.user = user;
	
	}
	

}
