package com.project.Banking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.project.Banking.dao.BankAccountDao;
import com.project.Banking.exception.AccountNotCreated;
import com.project.Banking.exception.IncorrectPin;
import com.project.Banking.exception.InsufficientBalance;
import com.project.Banking.exception.InvalidAmount;
import com.project.Banking.response.ResponseStructure;
import com.project.Banking.dto.BankAccount;

@Service
public class BankAccountService {

	@Autowired
	BankAccountDao dao;
	
	ResponseStructure<BankAccount> structure = new ResponseStructure<>();
	
	public ResponseEntity<ResponseStructure<BankAccount>> createBankAccount(BankAccount account){ 
		account.setAcno(Long.parseLong("91"+account.getPhone()));
		account.setPin((int)Math.floor(Math.random()*10000));
		structure.setMessage("Account Created Successfully");
		structure.setStatus(HttpStatus.CREATED.value());
		structure.setData(dao.saveBankAccount(account));
		return new ResponseEntity<ResponseStructure<BankAccount>>(structure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<BankAccount>> findBankAccount(long accno) throws AccountNotCreated{
		
		BankAccount account = dao.findBankAccount(accno);
		if(account != null) {
			structure.setMessage("Account Deatils are :-");
			structure.setStatus(HttpStatus.FOUND.value());
			structure.setData(account);
			return new ResponseEntity<ResponseStructure<BankAccount>>(structure,HttpStatus.FOUND);
		}
		else {
			
			throw new AccountNotCreated("Account has not created yet");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> getBalance(long accno,int pin) throws AccountNotCreated, IncorrectPin, AccountNotCreated{
		
		BankAccount account = dao.findBankAccount(accno);
		if(account!=null) {
			if(account.getPin()==pin) {
				ResponseStructure<String> structure = new ResponseStructure<>();
				structure.setMessage("Your available balance is :-");
				structure.setStatus(HttpStatus.FOUND.value());
				structure.setData("Your available balance is Rs."+dao.getBalance(accno));
				return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.FOUND);
			}
			else {
				throw new IncorrectPin("You have entered wrong pin");
			}
		}
		else {
			throw new AccountNotCreated("Account has not created yet");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deposit(long accno,int amount,int pin) throws IncorrectPin, AccountNotCreated, InvalidAmount{
		BankAccount account = dao.findBankAccount(accno);
		if(account!=null) {
			if(account.getPin()==pin) {
				if(amount>0) {
				ResponseStructure<String> structure = new ResponseStructure<>();
				account.setBalance(account.getBalance()+amount);
				dao.saveBankAccount(account);
				structure.setMessage("Amount deposited Successfully");
				structure.setStatus(HttpStatus.FOUND.value());
				structure.setData("Your available balance is Rs."+account.getBalance());
				return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.FOUND);
				}
				else {
					throw new InvalidAmount("You have entered invalid amount");
				}
			}
			else {
				throw new IncorrectPin("You have entered wrong pin");
			}
		}
		else {
			throw new AccountNotCreated("Account has not created yet");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> withdraw(long accno,int amount,int pin) throws IncorrectPin, AccountNotCreated, InvalidAmount, InsufficientBalance{
		BankAccount account = dao.findBankAccount(accno);
		if(account!=null) {
			if(account.getPin()==pin) {
				if(amount>0&& amount<=account.getBalance()) {
				ResponseStructure<String> structure = new ResponseStructure<>();
				account.setBalance(account.getBalance()-amount);
				dao.saveBankAccount(account);
				structure.setMessage("Amount Withdrawn Successfully");
				structure.setStatus(HttpStatus.FOUND.value());
				structure.setData("Your available balance is Rs."+account.getBalance());
				return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.FOUND);
				}
				else if(amount>account.getBalance()) {
					throw new InsufficientBalance("You don't have enough balance to do this transcation");
				}
				else {
					throw new InvalidAmount("You have entered invalid amount");
				}
			}
			else {
				throw new IncorrectPin("You have entered wrong pin");
			}
		}
		else {
			throw new AccountNotCreated("Account has not created yet");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> sendMoney(long accno,long reciveraccno,int amount,int pin) throws IncorrectPin, AccountNotCreated, InvalidAmount, InsufficientBalance{
		BankAccount account = dao.findBankAccount(accno);
		BankAccount reciever = dao.findBankAccount(reciveraccno);
		if(account!=null ||  reciever!=null) {
			if(account.getPin()==pin) {
				if(amount>0 && amount<=account.getBalance()) {
				ResponseStructure<String> structure = new ResponseStructure<>();
				account.setBalance(account.getBalance()-amount);
				reciever.setBalance(reciever.getBalance()+amount);
				dao.saveBankAccount(account);
				dao.saveBankAccount(reciever);
				structure.setMessage("Amount Send Successfully");
				structure.setStatus(HttpStatus.FOUND.value());
				structure.setData("Your available balance is Rs."+account.getBalance());
				return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.FOUND);
				}
				else if(amount>account.getBalance()) {
					throw new InsufficientBalance("You don't have enough balance to do this transcation");
				}
				else {
					throw new InvalidAmount("You have entered invalid amount");
				}
			}
			else {
				throw new IncorrectPin("You have entered wrong pin");
			}
		}
		else {
			throw new AccountNotCreated("Account has not created yet");
		}
	}
}
