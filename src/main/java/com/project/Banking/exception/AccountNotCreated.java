package com.project.Banking.exception;

public class AccountNotCreated extends Exception {

	String message;

	public String getMessage() {
		return message;
	}
	
	public AccountNotCreated(String message) {
		this.message = message;
	}
}
