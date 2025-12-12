package com.manjiri.secure.project.api.exceptions;

public class RoleInUseException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4108373537933336279L;

	public RoleInUseException(Long id) {
		super("Role having id: "+id+" is in use. It cannot be deleted.");
	}

}
