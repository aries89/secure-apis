package com.manjiri.secure.project.api.exceptions;

public class RoleAlreadyExistsException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5814669033676941379L;

	public RoleAlreadyExistsException(String name) {
		super("Role having name: "+name+" already exists.");
	}

}
