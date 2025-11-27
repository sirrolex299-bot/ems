package com.project.Banking.exception;

public class InvalidAmount extends Exception {

	String message;
	
	public String getMessage() {
		return this.message;
	}
	
	public InvalidAmount(String message) {
		this.message=message;
	}
}
