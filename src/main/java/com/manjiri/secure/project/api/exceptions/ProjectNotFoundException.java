package com.manjiri.secure.project.api.exceptions;

public class ProjectNotFoundException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2461648156395892687L;

	public ProjectNotFoundException(Long id) {
		super("Project with id: "+id+" not found.");
	}

}
