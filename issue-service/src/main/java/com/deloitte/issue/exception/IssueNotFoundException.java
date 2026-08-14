package com.deloitte.issue.exception;


/**
 * Custom exception class for handling cases where an issue is not found.
 */
public class IssueNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public IssueNotFoundException(String message) {
        super(message);
    }
}