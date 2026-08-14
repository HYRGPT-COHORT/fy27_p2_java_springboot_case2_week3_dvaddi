package com.deloitte.product.exception;
/**
 * Exception thrown when an owner ID is not found.
 */
public class OwnerIdNotFoundException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public OwnerIdNotFoundException(String message) {
		super(message);
	}

}
