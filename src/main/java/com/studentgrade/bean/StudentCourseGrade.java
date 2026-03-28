package com.studentgrade.bean;

import java.math.BigDecimal;

public class StudentCourseGrade {

    private int studentId;
    private String studentName;
    private String studentEmail;

    private int courseId;
    private String courseName;
    private String courseCode;

    private BigDecimal totalObtained;
    private BigDecimal totalPossible;
    private BigDecimal percentage;
    private String grade;
	
	public int getStudentId() {
	
		return studentId;
	
	}
	
	public void setStudentId(int studentId) {
	
		this.studentId = studentId;
	
	}
	
	public String getStudentName() {
	
		return studentName;
	
	}
	
	public void setStudentName(String studentName) {
	
		this.studentName = studentName;
	
	}
	
	public String getStudentEmail() {
	
		return studentEmail;
	
	}
	
	public void setStudentEmail(String studentEmail) {
	
		this.studentEmail = studentEmail;
	
	}
	
	public int getCourseId() {
	
		return courseId;
	
	}
	
	public void setCourseId(int courseId) {
	
		this.courseId = courseId;
	
	}
	
	public String getCourseName() {
	
		return courseName;
	
	}
	
	public void setCourseName(String courseName) {
	
		this.courseName = courseName;
	
	}
	
	public String getCourseCode() {
	
		return courseCode;
	
	}
	
	public void setCourseCode(String courseCode) {
	
		this.courseCode = courseCode;
	
	}
	
	public BigDecimal getTotalObtained() {
	
		return totalObtained;
	
	}
	
	public void setTotalObtained(BigDecimal totalObtained) {
	
		this.totalObtained = totalObtained;
	
	}
	
	public BigDecimal getTotalPossible() {
	
		return totalPossible;
	
	}
	
	public void setTotalPossible(BigDecimal totalPossible) {
	
		this.totalPossible = totalPossible;
	
	}
	
	public BigDecimal getPercentage() {
	
		return percentage;
	
	}
	
	public void setPercentage(BigDecimal percentage) {
	
		this.percentage = percentage;
	
	}
	
	public String getGrade() {
	
		return grade;
	
	}
	
	public void setGrade(String grade) {
	
		this.grade = grade;
	
	}

}
