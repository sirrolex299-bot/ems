package com.project.Banking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.Banking.exception.AccountNotCreated;
import com.project.Banking.exception.IncorrectPin;
import com.project.Banking.exception.InsufficientBalance;
import com.project.Banking.exception.InvalidAmount;
import com.project.Banking.response.ResponseStructure;
import com.project.Banking.dto.BankAccount;
import com.project.Banking.service.BankAccountService;

@RestController
public class BankAccountController {

	@Autowired
	BankAccountService service;
	
	@PostMapping("/createAccount")
	public ResponseEntity<ResponseStructure<BankAccount>> createBankAccount(@RequestBody BankAccount account){
		return service.createBankAccount(account);
	}
	
	@GetMapping("/getAccount")
	public ResponseEntity<ResponseStructure<BankAccount>> findBankAccount(@RequestParam long accno) throws AccountNotCreated{
		return service.findBankAccount(accno);
	}
	
	@GetMapping("/getBalance")
	public ResponseEntity<ResponseStructure<String>> getBalance(@RequestParam long accno,@RequestParam int pin) throws AccountNotCreated, IncorrectPin{
		return service.getBalance(accno, pin);
	}
	
	@PatchMapping("/deposit")
	public ResponseEntity<ResponseStructure<String>> deposit(@RequestParam long accno,@RequestParam int amount,@RequestParam int pin) throws AccountNotCreated, IncorrectPin, InvalidAmount{
		
		return service.deposit(accno, amount, pin);
	}
	
	@PatchMapping("/withdraw")
	public ResponseEntity<ResponseStructure<String>> withdraw(@RequestParam long accno,@RequestParam int amount,@RequestParam int pin) throws AccountNotCreated, IncorrectPin, InvalidAmount, InsufficientBalance{
		return service.withdraw(accno, amount, pin);
	}
	
	@PatchMapping("/sendMoney")
	public ResponseEntity<ResponseStructure<String>> sendMoney(@RequestParam long accno,@RequestParam long friendaccno,@RequestParam int amount,@RequestParam int pin) throws AccountNotCreated, IncorrectPin, InvalidAmount, InsufficientBalance{
		return service.sendMoney(accno, friendaccno, amount, pin);
	}
	
}
