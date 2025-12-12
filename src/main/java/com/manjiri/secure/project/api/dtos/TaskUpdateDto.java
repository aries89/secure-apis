package com.manjiri.secure.project.api.dtos;

public class TaskUpdateDto {
	
	private String title;
	
	private String description;
	
	private Long projectId;
	
	private Long assignedToId;
	
	public TaskUpdateDto() {
		
	}

	public TaskUpdateDto(String title, String description, Long projectId, Long assignedToId) {
		
		this.title = title;
		this.description = description;
		this.projectId = projectId;
		this.assignedToId = assignedToId;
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

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public Long getAssignedToId() {
		return assignedToId;
	}

	public void setAssignedToId(Long assignedToId) {
		this.assignedToId = assignedToId;
	}
	
	
	

}
