package com.deloitte.user.exception;

public class InCompleteUserDetailsException extends Exception {
	
	private static final long serialVersionUID = 1L;

	
	public InCompleteUserDetailsException(String message) {
		super(message);
	}

}
