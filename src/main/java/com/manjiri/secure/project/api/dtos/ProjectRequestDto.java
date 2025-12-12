package com.manjiri.secure.project.api.dtos;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProjectRequestDto {
	
	@NotNull
	@NotBlank
	private String name;
	
	@NotNull
	private Long ownerId;
	
	private List<TaskNestedDto> tasks;
	
	public ProjectRequestDto() {
		
	}

	public ProjectRequestDto(@NotNull @NotBlank String name, @NotNull Long ownerId, List<TaskNestedDto> tasks) {
		
		this.name = name;
		this.ownerId = ownerId;
		this.tasks = tasks;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	public List<TaskNestedDto> getTasks() {
		return tasks;
	}

	public void setTasks(List<TaskNestedDto> tasks) {
		this.tasks = tasks;
	}
	
	
	

}
