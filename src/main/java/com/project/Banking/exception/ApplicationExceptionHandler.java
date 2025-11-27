package com.project.Banking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.project.Banking.response.ResponseStructure;

@RestControllerAdvice
public class ApplicationExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(AccountNotCreated.class)
	public ResponseEntity<ResponseStructure<String>> accountNotFound(AccountNotCreated a){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setMessage(a.getMessage());
		structure.setStatus(HttpStatus.BAD_REQUEST.value());
		structure.setData("Please create account first");
		
		return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(IncorrectPin.class)
	public ResponseEntity<ResponseStructure<String>> incorrectPin(IncorrectPin pin){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setMessage(pin.getMessage());
		structure.setStatus(HttpStatus.BAD_REQUEST.value());
		structure.setData("Please re-check your pin");
		
		return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(InvalidAmount.class)
	public ResponseEntity<ResponseStructure<String>> invalidAmount(InvalidAmount pin){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setMessage(pin.getMessage());
		structure.setStatus(HttpStatus.BAD_REQUEST.value());
		structure.setData("Try with amount greater than 0");
		
		return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(InsufficientBalance.class)
	public ResponseEntity<ResponseStructure<String>> insufficientBalance(InsufficientBalance pin){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setMessage(pin.getMessage());
		structure.setStatus(HttpStatus.BAD_REQUEST.value());
		structure.setData("Enter amount less than or equal to balance");
		
		return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.BAD_REQUEST);
	}
}
