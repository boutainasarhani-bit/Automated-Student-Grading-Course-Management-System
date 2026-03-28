package com.studentgrade.bean;

import java.sql.Timestamp;

public class User {
	private int userId;
	private String username;
	private String password;
	private String role;
	private String email;
	private String fullName;
	private String phoneNumber;
	private String gender;
	private Timestamp create_at;
	
	private String department;
	private String ProfileImage;
	



	public User() {
	}

	public User(String username, String password, String role, String email, String fullName, Timestamp create_at, String department) {
		this.username = username;
		this.password = password;
		this.role = role;
		this.email = email;
		this.fullName = fullName;
		this.create_at = create_at;
		this.department = department;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Timestamp getCreate_at() {
		return create_at;
	}

	public void setCreate_at(Timestamp create_at) {
		this.create_at = create_at;
	}
	
	public String getDepartment() { return department; }
	public void setDepartment(String department) { this.department = department; }

	
	public String getProfileImage() {
	
		return ProfileImage;
	
	}

	
	public void setProfileImage(String profileImage) {
	
		ProfileImage = profileImage;
	
	}
	
	
	
}