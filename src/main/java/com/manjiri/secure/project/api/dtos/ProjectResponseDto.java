package com.manjiri.secure.project.api.dtos;

import java.util.List;

public class ProjectResponseDto {
	
	private Long id;
	
	private String name;
	
	private String username;
	
	private List<TaskResponseDto> tasks;
	
	public ProjectResponseDto() {
		
	}

	public ProjectResponseDto(Long id, String name, String username, List<TaskResponseDto> tasks) {
		
		this.id = id;
		this.name = name;
		this.username = username;
		this.tasks = tasks;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public List<TaskResponseDto> getTasks() {
		return tasks;
	}

	public void setTasks(List<TaskResponseDto> tasks) {
		this.tasks = tasks;
	}
	
	

}
