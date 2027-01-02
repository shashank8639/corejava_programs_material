package com.core4.bank_prj;

import java.util.Random;

//BusinessLogic
public class BankService {

	//Framework will not work
	private long accountNum = 109901017780l;
	BankRepository repository;
	
	{
		repository = new BankRepository();
	}

	public void generateAccountNumAndPin(BankModel model) {
		
		Random random = new Random();
		
		model.setAccountNo(accountNum++);
		
		int pin = 1000 + random.nextInt(9000);
		
		model.setPIN(pin);
		
	}
	public BankModel validateAccount(String accountHolder, int pin) {

		BankModel account = repository.validateAccount(accountHolder, pin);
		
		if(account!= null)
			return account;
		
		//Explicitly raising exception
		try {
			throw new InvalidCredentialsException("Invalid credentials");
			
		} catch (InvalidCredentialsException e) {
			System.err.println("Invalid credentials check username and password");
		}
		
		return null;
	}

	public void saveAccount(BankModel account) {

		this.generateAccountNumAndPin(account);
		
		repository.saveAccount(account);
	}

	public void getAll() {

		repository.getAll();
	}
	public void withdraw(BankModel currentAccount,int choice, double amount) {

		repository.updateAccount(currentAccount, choice, amount);
	}
	public void deposit(BankModel currentAccount,int choice, double amount) {

		repository.updateAccount(currentAccount, choice, amount);
	}
	public void showTransactions(BankModel currentAccount) {

		
	}
	public void sendMoney(double amount, BankModel currentAccount, String receiver) {

		repository.sendMoney(amount, currentAccount, receiver);
	}
	
	
}
