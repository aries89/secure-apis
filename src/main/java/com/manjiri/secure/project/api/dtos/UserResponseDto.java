package com.manjiri.secure.project.api.dtos;

import java.util.List;

public class UserResponseDto {
	
	private Long id;
	
	private String username;
	
	private Boolean active;
	
	private List<RoleResponseDto> roles;
	
	private List<ProjectResponseDto> projects;

	public UserResponseDto() {
		
	}

	public UserResponseDto(Long id, String username, Boolean active, List<RoleResponseDto> roles,
			List<ProjectResponseDto> projects) {
		
		this.id = id;
		this.username = username;
		this.active = active;
		this.roles = roles;
		this.projects = projects;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Boolean isActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public List<RoleResponseDto> getRoles() {
		return roles;
	}

	public void setRoles(List<RoleResponseDto> roles) {
		this.roles = roles;
	}

	public List<ProjectResponseDto> getProjects() {
		return projects;
	}

	public void setProjects(List<ProjectResponseDto> projects) {
		this.projects = projects;
	}
	
	
	
	

}
