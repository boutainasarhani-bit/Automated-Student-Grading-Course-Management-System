package com.studentgrade.bean;

public class CourseResources {
	
	private int resourceId;
	private String resourceName;
	private String resourceType;
	private String filePath;
	private String linkUrl;
	private long fileSize;
	private String description;
	private String uploadDate;

	// Constructor
	public CourseResources(int resourceId, String resourceName, String resourceType, String filePath, String linkUrl,
			long fileSize, String description, String uploadDate) {
		this.resourceId = resourceId;
		this.resourceName = resourceName;
		this.resourceType = resourceType;
		this.filePath = filePath;
		this.linkUrl = linkUrl;
		this.fileSize = fileSize;
		this.description = description;
		this.uploadDate = uploadDate;
	}

	// Getters
	public int getResourceId() {
		return resourceId;
	}

	public String getResourceName() {
		return resourceName;
	}

	public String getResourceType() {
		return resourceType;
	}

	public String getFilePath() {
		return filePath;
	}

	public String getLinkUrl() {
		return linkUrl;
	}

	public long getFileSize() {
		return fileSize;
	}

	public String getDescription() {
		return description;
	}

	public String getUploadDate() {
		return uploadDate;
	}

	public void setResourceId(int resourceId) {
		this.resourceId = resourceId;
	}

	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}

	public void setResourceType(String resourceType) {
		this.resourceType = resourceType;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public void setLinkUrl(String linkUrl) {
		this.linkUrl = linkUrl;
	}

	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setUploadDate(String uploadDate) {
		this.uploadDate = uploadDate;
	}

}
