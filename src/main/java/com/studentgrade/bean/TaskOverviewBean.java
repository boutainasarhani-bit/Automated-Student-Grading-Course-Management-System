package com.studentgrade.bean;

import java.util.Date;

public class TaskOverviewBean {

    private int taskId;
    private String taskTitle;
    private String taskType;
    private Date deadline;
    private Date updatedAt;

    private int completedStudents;
    private int totalStudents;

    public TaskOverviewBean() {}

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getCompletedStudents() {
        return completedStudents;
    }

    public void setCompletedStudents(int completedStudents) {
        this.completedStudents = completedStudents;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(int totalStudents) {
        this.totalStudents = totalStudents;
    }
}
