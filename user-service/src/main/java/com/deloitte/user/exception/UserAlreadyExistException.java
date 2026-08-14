package com.deloitte.user.exception;

public class UserAlreadyExistException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public UserAlreadyExistException(String message) {
		super(message);
	}

}
