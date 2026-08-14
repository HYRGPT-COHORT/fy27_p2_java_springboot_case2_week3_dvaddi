package com.deloitte.issue.exception;

public class ProjectIdNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProjectIdNotFoundException(String message) {
        super(message);
    }
}