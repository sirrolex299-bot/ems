package com.project.Banking.exception;

public class InsufficientBalance extends Exception {

	String message;
	
	public String getMessage() {
		return this.message;
	}
	
	public InsufficientBalance(String message) {
		this.message=message;
	}
}
