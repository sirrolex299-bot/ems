package com.project.Banking.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Banking.dto.BankAccount;

public interface BankRepo extends JpaRepository<BankAccount, Integer>  {

	BankAccount findBankAccountByAccno(long acno);
}
