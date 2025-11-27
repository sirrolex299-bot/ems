package com.project.Banking.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.Banking.dto.BankAccount;
import com.project.Banking.repo.BankRepo;

@Repository
public class BankAccountDao {

	@Autowired
	BankRepo repo;
	
	public BankAccount saveBankAccount(BankAccount account) {
		return repo.save(account);
	}
	
	public BankAccount findBankAccount(long accno) {
		
		BankAccount account = repo.findBankAccountByAccno(accno);
		
		if(account!=null) {
			return account;
		}
		else {
			return null;
		}
	}
	
	public int getBalance(long accno) {
		BankAccount account = repo.findBankAccountByAccno(accno);
		if(account!=null) {
			return account.getBalance();
		}
		else {
			return -1;
		}
	}
	
	public int deposit(long accno,int amount) {
		BankAccount account = repo.findBankAccountByAccno(accno);
		
		int balance = account.getBalance()+amount;
		account.setBalance(balance);
		repo.save(account);
		return balance;
	}
	
	public int withdraw(long accno,int pin,int amount) {
		BankAccount account = repo.findBankAccountByAccno(accno);
		
		int withdraw = account.getBalance()-amount;
		account.setBalance(withdraw);
		repo.save(account);
		return withdraw;
	}
	
	public int sendMoney(long accno,long reciever,int amount ,int pin) {
		BankAccount sender = repo.findBankAccountByAccno(accno);
		BankAccount recieve  = repo.findBankAccountByAccno(accno);
		sender.setBalance(sender.getBalance()-amount);
		recieve.setBalance(recieve.getBalance()+ amount);
		return sender.getBalance();
	}

}
