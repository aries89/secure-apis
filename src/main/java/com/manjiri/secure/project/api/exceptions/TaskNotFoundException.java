package com.manjiri.secure.project.api.exceptions;

public class TaskNotFoundException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7319604981236389493L;

	public TaskNotFoundException(Long id) {
		super("Task with id: "+id+" not found.");
	}

}
