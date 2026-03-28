package com.studentgrade.bean;

import java.sql.Timestamp;

public class Course {
	private int courseId;
	private String department;
	private String courseCode;
	private String courseName;
	private int credits;
	private String semester;
	private String courseDuration;
	private String deptSpecificValue;
	private String deptSpecificLabel;
	private int teacherId;
	private Timestamp createAt;
	private java.sql.Timestamp  updateAt;
	private int studentCount;
	private String courseImage;
	private String teacherName;


	
	public int getStudentCount() {
	
		return studentCount;
	
	}

	
	public void setStudentCount(int studentCount) {
	
		this.studentCount = studentCount;
	
	}

	public Course() {
	}





	public Course(int courseId, String department, String courseCode, String courseName, int credits, String semester,
			String courseDuration, String deptSpecificValue, String deptSpecificLabel, int teacherId,
			Timestamp createAt, Timestamp updateAt, int studentCount , String courseImage , String teacherName) {

		super();
		this.courseId = courseId;
		this.department = department;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.credits = credits;
		this.semester = semester;
		this.courseDuration = courseDuration;
		this.deptSpecificValue = deptSpecificValue;
		this.deptSpecificLabel = deptSpecificLabel;
		this.teacherId = teacherId;
		this.createAt = createAt;
		this.updateAt = updateAt;
		this.studentCount = studentCount;
		this.courseImage=courseImage;
		this.teacherName=teacherName;

	}


	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCourseCode() {
		return courseCode;
	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public int getCredits() {
		return credits;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public String getCourseDuration() {
		return courseDuration;
	}

	public void setCourseDuration(String courseDuration) {
		this.courseDuration = courseDuration;
	}

	public String getDeptSpecificValue() {
		return deptSpecificValue;
	}

	public void setDeptSpecificValue(String deptSpecificValue) {
		this.deptSpecificValue = deptSpecificValue;
	}

	public String getDeptSpecificLabel() {
		return deptSpecificLabel;
	}

	public void setDeptSpecificLabel(String deptSpecificLabel) {
		this.deptSpecificLabel = deptSpecificLabel;
	}

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public Timestamp getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Timestamp createAt) {
		this.createAt = createAt;
	}


	
	public java.sql.Timestamp getUpdateAt() {
	
		return updateAt;
	
	}


	
	public void setUpdateAt(java.sql.Timestamp updateAt) {
	
		this.updateAt = updateAt;
	
	}


	
	public String getCourseImage() {
	
		return courseImage;
	
	}


	
	public void setCourseImage(String courseImage) {
	
		this.courseImage = courseImage;
	
	}


	
	public String getTeacherName() {
	
		return teacherName;
	
	}


	
	public void setTeacherName(String teacherName) {
	
		this.teacherName = teacherName;
	
	}
	
	


	
}