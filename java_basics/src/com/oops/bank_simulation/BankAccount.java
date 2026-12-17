package com.oops.bank_simulation;

public class BankAccount {

	long accNumber;
	int pin;
	String accHolder;
	double balance;
	String[] transactions; //{ 50 - for tea
	int transactionsCount;
	public BankAccount(long accNumber, int pin, String accHolder, double balance) {
		super();
		this.accNumber = accNumber;
		this.pin = pin;
		this.accHolder = accHolder;
		this.balance = balance;
		this.transactions = new String[10];
		this.transactionsCount = 0;
	}
	
	public boolean validateAccNumber(long accNumber) {

		return this.accNumber == accNumber;
	}
	
	public boolean validatePin(int enteredPin) {

		return this.pin == enteredPin;
	}
	
	public void deposit(double amount) {
		if(amount <= 0) {
			System.out.println("Invalid deposit amount.");
			return;
		}
		
		this.balance += amount;
		addTransaction("Deposited: +₹"+amount+" | Balance: ₹"+balance);
		System.out.println("Deposited ₹"+amount+" successfully");
	}
	
	public void withdrawAmt(double amount) {

		if (amount <= 0) {
			System.out.println("Invalid withdrawl amount.");

		} else if (amount > this.balance) {
			
			System.out.println("Insufficient funds! Current balance: ₹"+this.balance);
		}else {

			this.balance -= amount;
			addTransaction("Withdrawn: ₹"+amount+" | Balance: ₹"+this.balance);
			System.out.println("Withdrawn ₹"+amount+" successfully.");
		}
	}
	private void checkBalance(long accNumber, int pin) {

		//multiple accts - 4 (Rahul, krishna, mohan, kiran)
	}
	
	
	private void addTransaction(String desc) {

		if(transactionsCount < transactions.length) {
			transactions[transactionsCount] = desc;
			transactionsCount++;
		}
		
		// transactions can be increase At the begin limit is 10 
		// you should increase automatically the transactions without
		// getting runtime errors
	}
	
	public void sendMoney(BankAccount receiver, double amount) {

		if (amount <= 0) {
			System.out.println("Invalid withdrawl amount.");

		} else if (amount > this.balance) {
			
			System.out.println("Insufficient funds! Current balance: ₹"+this.balance);
		}
		
		this.balance -= amount;
		addTransaction("Sent ₹"+amount+" to "+receiver.accHolder+" (A/C "+receiver.accNumber+" ) | Balance: ₹"+this.balance);
	
	
		receiver.balance += amount;
		receiver.addTransaction("Received ₹"+amount+" from "+this.accHolder+" (A/C "+this.accNumber+" ) | Balance: ₹"+receiver.balance);
	
		System.out.println("Successfully sent ₹"+amount+" to "+receiver.accHolder+"(A/C "+receiver.accNumber+" )");
	}
	
	public void showTransactions() {

		System.out.println("\n--- Transaction History ----- ");
		System.out.println("Acc Holder: "+this.accHolder);
		System.out.println("Acc Num: "+this.accNumber);
		System.out.println("Current balance: ₹"+this.balance);
		System.out.println("----------------------------");
		
		if(transactionsCount == 0) {
			System.out.println("No transactions found.");
		} else {
			
			for (int i = 0; i < transactions.length; i++) {
				System.out.println((i+1)+". "+transactions[i]);
			}
		}
	}
}
