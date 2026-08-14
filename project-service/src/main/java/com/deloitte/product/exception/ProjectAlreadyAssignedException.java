package com.deloitte.product.exception;
/**
 * Exception thrown when a project is already assigned to an owner.
 */
public class ProjectAlreadyAssignedException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public ProjectAlreadyAssignedException(String message) {
		super(message);
	}

}
