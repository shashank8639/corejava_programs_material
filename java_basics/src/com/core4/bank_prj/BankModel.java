package com.core4.bank_prj;


//Model - (Encapsulation) to collect the data
//Lombok
public class BankModel {

	private long id;
	private String accountHolder;
	private double balance;
	private long accountNo;
	private int PIN;
	private boolean isAdmin;
	String[] transactions; //{ 50 - for tea
	int transactionsCount;
	
	public BankModel() {

	}
	
	public BankModel(long id, String accountHolder, double balance) {
		super();
		this.id = id;
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.transactions = new String[1000];
	}

	
	public String[] getTransactions() {
		return transactions;
	}

	public void setTransactions(String[] transactions) {
		this.transactions = transactions;
		transactionsCount++;
	}

	public boolean isAdmin() {
		return isAdmin;
	}

	public void setAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}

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
		System.out.println("bal: "+this.balance);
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
	
	private void addTransaction(String desc) {

		if(transactionsCount < transactions.length) {
			transactions[transactionsCount] = desc;
			transactionsCount++;
		}
		
		// transactions can be increase At the begin limit is 10 
		// you should increase automatically the transactions without
		// getting runtime errors
	}
	
	public void showTransactions() {

		System.out.println("\n--- Transaction History ----- ");
		System.out.println("Acc Holder: "+accountHolder);
		System.out.println("Acc Num: "+accountNo);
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
