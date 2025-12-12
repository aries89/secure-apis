package com.manjiri.secure.project.api.exceptions;

public class UserNotFoundException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6674003666850479626L;

	public UserNotFoundException(String username) {
		super("User having username :"+username+" does not exist.");
	}
	
	public UserNotFoundException(Long id) {
		super("User having id :"+id+" does not exist.");
	}

}
