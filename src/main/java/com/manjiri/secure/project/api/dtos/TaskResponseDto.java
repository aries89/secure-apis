package com.manjiri.secure.project.api.dtos;

public class TaskResponseDto {
	
	private Long id;
	
	private String title;
	
	private String description;
	
	private String assignedTo;
	
	private String projectName;
	
	public TaskResponseDto() {
		
	}

	public TaskResponseDto(Long id, String title, String description, String assignedTo, String projectName) {
		
		this.id = id;
		this.title = title;
		this.description = description;
		this.assignedTo = assignedTo;
		this.projectName = projectName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	
	
}
