package com.manjiri.secure.project.api.dtos;

public class ProjectUpdateDto {
	
	
	private String name;
	
	private Long ownerId;
	
	private Boolean reassignTasksToNewOwner;
	
	public ProjectUpdateDto() {
		
	}

	public ProjectUpdateDto(String name, Long ownerId, boolean reassignTasksToNewOwner) {
		
		this.name = name;
		this.ownerId = ownerId;
		this.reassignTasksToNewOwner = reassignTasksToNewOwner;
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

	public boolean isReassignTasksToNewOwner() {
		return reassignTasksToNewOwner;
	}

	public void setReassignTasksToNewOwner(boolean reassignTasksToNewOwner) {
		this.reassignTasksToNewOwner = reassignTasksToNewOwner;
	}
	
	

}
