package com.manjiri.secure.project.api.dtos;

public class TaskNestedDto {
	
	private String title;
	
	private String description;
	
	public TaskNestedDto() {
		
	}

	public TaskNestedDto(String title, String description) {
		
		this.title = title;
		this.description = description;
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
	
	

}
