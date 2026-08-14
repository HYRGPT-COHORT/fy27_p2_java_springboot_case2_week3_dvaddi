package com.deloitte.product.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice

/**
 * Global exception handler for handling custom exceptions in the application.
 * This class provides methods to handle specific exceptions and return appropriate HTTP responses.
 */
public class GlobalExceptionHandler {
	@ExceptionHandler(OwnerIdNotFoundException.class)
	public ResponseEntity<String> OwnerIdNotFoundException(OwnerIdNotFoundException e) {
		return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ProjectNotFoundException.class)
	public ResponseEntity<String> ProjectNotFoundException(ProjectNotFoundException e) {
		return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(ProjectAlreadyAssignedException.class)
	public ResponseEntity<String> ProjectAlreadyAssignedException(ProjectAlreadyAssignedException e) {
		return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
	}
}
