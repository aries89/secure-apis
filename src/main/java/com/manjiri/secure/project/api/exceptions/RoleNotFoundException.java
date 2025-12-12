package com.manjiri.secure.project.api.exceptions;

import java.util.List;

public class RoleNotFoundException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4472664124675589702L;

	public RoleNotFoundException(Long roleId) {
		super("Role having id: "+roleId+" not found.");
	}
	
	public RoleNotFoundException(List<Long> roleIds) {
		super("Role having ids: "+roleIds+" not found.");
	}
	
	public RoleNotFoundException(String name) {
		super("Role having name: "+name+" not found.");
	}

}
