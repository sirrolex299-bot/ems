package com.project.Banking.exception;

public class IncorrectPin extends Exception {

	String message;
	
	public String getMessage() {
		return this.message;
	}
	public IncorrectPin(String message) {
		this.message=message;
	}
}
