package com.manjiri.secure.project.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TaskRequestDto {
	
	@NotNull
	@NotBlank
	private String title;
	
	@NotNull
	@NotBlank
	private String description;
	
	@NotNull
	private Long projectId;
	
	@NotNull
	private Long assignedToId;
	
	public TaskRequestDto() {
		
	}

	public TaskRequestDto(@NotNull @NotBlank String title, @NotNull @NotBlank String description,
			@NotNull Long projectId, @NotNull Long assignedToId) {
		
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
