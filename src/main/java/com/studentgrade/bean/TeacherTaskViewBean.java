package com.studentgrade.bean;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class TeacherTaskViewBean {

    private int taskId;
    private int courseId;
    private int teacherId;
    private String taskTitle;
    private String taskType;
    private Timestamp deadline;
    private Timestamp taskUpdatedAt;

    private int studentId;
    private String studentName;
    private String studentEmail;
    private Timestamp enrollmentDate;
    private String enrollmentStatus;

    private int statusId;
    private String completionStatus;
    private BigDecimal marksObtained;
    private String feedback;
    private Timestamp markedAt;

    private int submissionId;
    private String submissionText;
    private String submissionFiles;
    private Timestamp submittedAt;
    private boolean latest;
    private String course_name;
    private String course_code;
    private String department;
    private String task_description;
    private String taskfile_path;
    private String profileImage;






    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { this.taskId = taskId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }

    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }

    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }

    public Timestamp getDeadline() { return deadline; }
    public void setDeadline(Timestamp deadline) { this.deadline = deadline; }

    public Timestamp getTaskUpdatedAt() { return taskUpdatedAt; }
    public void setTaskUpdatedAt(Timestamp taskUpdatedAt) { this.taskUpdatedAt = taskUpdatedAt; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public Timestamp getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(Timestamp enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public String getEnrollmentStatus() { return enrollmentStatus; }
    public void setEnrollmentStatus(String enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }

    public int getStatusId() { return statusId; }
    public void setStatusId(int statusId) { this.statusId = statusId; }

    public String getCompletionStatus() { return completionStatus; }
    public void setCompletionStatus(String completionStatus) { this.completionStatus = completionStatus; }

    public BigDecimal getMarksObtained() { return marksObtained; }
    public void setMarksObtained(BigDecimal marksObtained) { this.marksObtained = marksObtained; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public Timestamp getMarkedAt() { return markedAt; }
    public void setMarkedAt(Timestamp markedAt) { this.markedAt = markedAt; }

    public int getSubmissionId() { return submissionId; }
    public void setSubmissionId(int submissionId) { this.submissionId = submissionId; }

    public String getSubmissionText() { return submissionText; }
    public void setSubmissionText(String submissionText) { this.submissionText = submissionText; }

    public String getSubmissionFiles() { return submissionFiles; }
    public void setSubmissionFiles(String submissionFiles) { this.submissionFiles = submissionFiles; }

    public Timestamp getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Timestamp submittedAt) { this.submittedAt = submittedAt; }

    public boolean isLatest() { return latest; }
    public void setLatest(boolean latest) { this.latest = latest; }
	
	public String getCourse_name() {
	
		return course_name;
	
	}
	
	public void setCourse_name(String course_name) {
	
		this.course_name = course_name;
	
	}
	
	public String getCourse_code() {
	
		return course_code;
	
	}
	
	public void setCourse_code(String course_code) {
	
		this.course_code = course_code;
	
	}
	
	public String getDepartment() {
	
		return department;
	
	}
	
	public void setDepartment(String department) {
	
		this.department = department;
	
	}
	
	public String getTask_description() {
	
		return task_description;
	
	}
	
	public void setTask_description(String task_description) {
	
		this.task_description = task_description;
	
	}
	
	public String getTaskfile_path() {
	
		return taskfile_path;
	
	}
	
	public void setTaskfile_path(String taskfile_path) {
	
		this.taskfile_path = taskfile_path;
	
	}
	
	public String getProfileImage() {
	
		return profileImage;
	
	}
	
	public void setProfileImage(String profileImage) {
	
		this.profileImage = profileImage;
	
	}
	
    
    
    
}
