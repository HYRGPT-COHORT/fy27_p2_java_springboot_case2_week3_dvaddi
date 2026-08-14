package com.deloitte.issue.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(IssueNotFoundException.class)
    public ResponseEntity<String> IssueNotFoundException(IssueNotFoundException ex) {

        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
	@ExceptionHandler(ProjectIdNotFoundException.class)
		public ResponseEntity<String> ProjectNotFoundException(ProjectIdNotFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(AssigneeIdNotFoundException.class)
    public ResponseEntity<String> AssigneeIdNotFoundException(AssigneeIdNotFoundException ex) {

        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
	
}
