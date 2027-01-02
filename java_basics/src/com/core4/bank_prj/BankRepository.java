package com.core4.bank_prj;


public class BankRepository {

	BankModel[] accounts = new BankModel[100];

	int numOfAccounts;
	static int accountIds = 1001;
	
	{
		loadAccounts();
	}

	public BankModel[] getAccounts() {
		
		return accounts;
	}
	
	public boolean checkAccountNo(BankModel[] accounts, long accNum) {

		for(BankModel account: accounts) {
			if(account !=null && account.getAccountNo()==accNum)
				return true;
		}
		return false;
	}
	
	
	//we can use this method for both deposit as well as withdraw
	public void updateAccount(BankModel account, int choice, double amount) {

		System.out.println("DEBUG- in update");
		int index = getIndexOfAccount(account);
		
		//if value is 1
		if(choice == 1) {
			//deposit
			double updatedBalance = account.getBalance() + amount;
			account.setBalance(updatedBalance);
			
			
			accounts[index] = account;
		} else {
			//withdraw
			double updatedBalance = account.getBalance() - amount;
			account.setBalance(updatedBalance);
			
			System.out.println("In withdraw");
			accounts[index] = account;
			System.out.println(accounts[index]);
		}
	}
	
	
	private int getIndexOfAccount(BankModel account) {

		for(int i=0; i < accounts.length; i++) {
			
			if(accounts[i].getAccountNo() == account.getAccountNo())
				return i;
		}
		return -1;
	}

	public void saveAccount(BankModel model) {

		System.out.println("=== Repos save method ===");
		
		if(numOfAccounts == 0) {
			model.setAdmin(true);
		}
		model.setId(accountIds++);
		
		accounts[numOfAccounts++] = model;
		
		//WHile saving account we keep track of account no. in extra array
		// to easily track and update deposit and withdraw
		
		System.out.println(model);
		System.out.println("Your pin is : "+model.getPIN());
		System.out.println("Data is saved");
	}

	public void getAll() {
		loadAccounts();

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

	
	
	
	private void loadAccounts() {

		accounts[0] = new BankModel(101, "kishan", 3000);
		accounts[0].setPIN(1234);
		accounts[0].setAccountNo(100557701);
				
		accounts[1] = new BankModel(102, "ravi", 3000);
		accounts[1].setPIN(1234);
		accounts[1].setAccountNo(100557702);
		
		accounts[2] = new BankModel(103, "shiva", 3000);
		accounts[2].setPIN(1234);
		accounts[2].setAccountNo(100557703);
		
		accounts[3] = new BankModel(104, "naveen", 3000);
		accounts[3].setPIN(1234);
		accounts[3].setAccountNo(100557704);
	}

	public void sendMoney(double amount, BankModel currentAccount, String receiver) {

		BankModel receiverAccount = getAccountByName(receiver);
	
		System.out.println("BEfore transfer");
		System.out.println("Sender bal: "+currentAccount.getBalance());
		System.out.println("Receiver bal: "+receiverAccount.getBalance());
		//debit (consider it as withdraw choice=2)
		//update sender account
	
		this.updateAccount(currentAccount, 2, amount);
		
		//credit (assume deposit choice= 1)
		//update receiver account
		this.updateAccount(receiverAccount, 1, amount);
		

		System.out.println("After transfer");
		
		System.out.println("Sender bal: "+currentAccount.getBalance());
		System.out.println("Receiver bal: "+receiverAccount.getBalance());
	}
	
	private BankModel getAccountByName(String name) {

		for(BankModel account: accounts) {
			if(account!=null && account.getAccountHolder().equals(name))
				return account;
		}
		return null;
	}

}
