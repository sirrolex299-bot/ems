package com.project.Banking.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Entity(name="Bank_Accounts")
public class BankAccount {

	@Id
	private long accno;
	@Column(name="Name")
	@NotNull(message = "Name can't be Null")
	@NotBlank(message = "Name can't be Blank")
	private String name;
	@Column(unique=true)
	@Min(value = 6000000000l)
	@Max(value = 9999999999l)
	private long phone;
	@NotNull(message = "Address can't be Null")
	@NotBlank(message = "Address can't be Blank")
	private String address;
	private String email;
	private int balance;
	@Column(name="Account_Type")
	private String type;
	private int pin;
	
	public long getAcno() {
		return accno;
	}
	public void setAcno(long accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}
	public void setAccHolder(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String gettype() {
		return type;
	}
	public void settype(String type) {
		this.type = type;
	}
	
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "BankAccount [accno=" + accno + ", name=" + name + ", phone=" + phone + ", address=" + address
				+ ", email=" + email + ", balance=" + balance + ", type=" + type + "]";
	}
	
	
}
