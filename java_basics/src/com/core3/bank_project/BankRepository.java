package com.core3.bank_project;

import java.util.Random;

public class BankRepository {

	BankModel[] accounts = new BankModel[100];
	long[] accountNums = new long[100];
	int[] pins = new int[100];
	int numOfAccounts;
	static int accountIds = 1001;
	
	public void generateAccountNumAndPin(BankModel model) {

		model.setId(accountIds);
		
		accountIds++;
		Random random = new Random();
		long accountNo;
		
		do {
			accountNo = 1000_000_000l + random.nextLong(9000_000_000l);
			accountNo /= 10;
			
		} while (checkAccountNo(accounts, accountNo));
		
		
		model.setAccountNo(accountNo);
		
		int pin = 1000 + random.nextInt(9000);
		
		model.setPIN(pin);
		
		//set model to accounts [ saving to list of accounts]
		
		accounts[numOfAccounts] = model;
	}
	
	public boolean checkAccountNo(BankModel[] accounts, long accNum) {

		for(BankModel account: accounts) {
			if(account !=null && account.getAccountNo()==accNum)
				return true;
		}
		return false;
	}
	
	public void saveAccount(BankModel model) {

		System.out.println("=== Repos save method ===");
		
		if(numOfAccounts == 0) {
			model.setAdmin(true);
		}
		
		this.generateAccountNumAndPin(model);
		numOfAccounts++;
		System.out.println(model);
		System.out.println("Your pin is : "+model.getPIN());
		System.out.println("Data is saved");
	}

	public void getAll() {
//		loadAccounts();

		System.out.println("==== All registered accounts ===");
		int sno=0;
		System.out.println("S no | Account No. | Balance | Holder Name");
		for(BankModel model: accounts) {
			if(model == null) break;
			sno++;
			System.out.print(sno+"    | ");
			System.out.print(model.getAccountNo()+"   | ");
			System.out.print(model.getBalance()+"      | ");
			System.out.println(model.getAccountHolder()+"      |");
		}
		System.out.println();
	}

	public BankModel validateAccount(String accountHolder, int pin) {

		System.out.println("DEBUG:  In repository");
		for(BankModel account: accounts) {
			if(account!=null)
				System.out.println("DEBUG:   name: "+account.getAccountHolder()+" pin: "+account.getPIN());
			
//			if(account !=null && account.getAccountHolder()==accountHolder && account.getPIN()==pin) {
				
			if(account!=null && accountHolder.equals(account.getAccountHolder()) && account.getPIN()==pin) {
				System.out.println("DEBUG SUCCESS in repo");
				System.out.println(account);
				return account;
			}
		}
		System.out.println("failed");
		return null;
	}

//	private void loadAccounts() {
//
//		accounts[0] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
//		accounts[1] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
//		accounts[2] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
//		accounts[3] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
//	}

}
