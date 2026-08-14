package com.deloitte.product.exception;
/**
 * Exception thrown when a project is not found.
 */
public class ProjectNotFoundException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public ProjectNotFoundException(String message) {
		super(message);
	}

}
