package com.core.bank_project;

import java.util.jar.Attributes.Name;

//Model - (Encapsulation)
public class BankModel {

	private long id;
	private String accountHolder;
	private double balance;
	private long accountNo;
	private int PIN;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		
		if(balance < 0)
			throw new IllegalArgumentException("Negative balance not accepted");
		
		this.balance = balance;
	}
	public long getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}
	public int getPIN() {
		return PIN;
	}
	public void setPIN(int pIN) {
		PIN = pIN;
	}
	@Override
	public String toString() {
		return "BankModel [id=" + id + ", accountHolder=" + accountHolder + ", balance=" + balance + ", accountNo="
				+ accountNo +"]";
	}
	
}
