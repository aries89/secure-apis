package com.manjiri.secure.project.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoleRequestDto {
	
	@NotNull
	@NotBlank
	private String name;
	
	public RoleRequestDto() {
		
	}
	
	public RoleRequestDto(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

}
