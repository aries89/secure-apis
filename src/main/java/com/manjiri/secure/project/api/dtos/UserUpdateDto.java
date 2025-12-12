package com.manjiri.secure.project.api.dtos;

import java.util.List;

public class UserUpdateDto {
	
	private String username;
	
	private String password;
	
	private Boolean active;
	
	private List<Long> roles;
	
	public UserUpdateDto() {
		
	}

	public UserUpdateDto(String username, String password, Boolean active, List<Long> roles) {
		
		this.username = username;
		this.password = password;
		this.active = active;
		this.roles = roles;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public List<Long> getRoles() {
		return roles;
	}

	public void setRoles(List<Long> roles) {
		this.roles = roles;
	}
	
	

}
