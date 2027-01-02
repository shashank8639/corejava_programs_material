package com.core4.bank_prj;

import java.util.Scanner;

public class BankController {

	BankService service;
	private BankModel currentAccount;

	{
		service = new BankService();
		System.out.println("Repository object is created");
	}

	
	public BankModel getCurrentAccount() {
		return currentAccount;
	}

	public void setCurrentAccount(BankModel currentAccount) {
		this.currentAccount = currentAccount;
	}

	public void bankMenu(Scanner scanner) {

		System.out.println("1.deposit 2.withdraw 3.send money 4.show transactions");
		System.out.println("Enter the choice:");
		int choice = scanner.nextInt();

		switch (choice) {

			case 1: this.deposit(scanner);
	
					break;
	
			case 2:  this.withdraw(scanner);
	
					break;
			case 3:  this.sendMoney(scanner);
	
				break;
	
			case 4: //			this.showTransactions(scanner);
				
				break;
			default:
				System.out.println("Invalid choice");
				break;
		}

	}

	private void deposit(Scanner scanner) {

		System.out.println("Enter the amount: ");

		double amount = scanner.nextDouble();
		service.deposit(currentAccount, 1, amount);
		System.out.println("Money is deposited");
	}

	private void sendMoney(Scanner scanner) {
		
		scanner.nextLine();
		System.out.println("Enter the receiver name: ");
		String receiver = scanner.nextLine();
		System.out.println("Enter the amount: ");
		double amount = scanner.nextDouble();
		
		service.sendMoney(amount, currentAccount, receiver);
	}

	private void withdraw(Scanner scanner) {

		System.out.println("Enter the amount: ");

		double amount = scanner.nextDouble();

		service.withdraw(currentAccount, 2, amount);
		System.out.println("Money is withdrawn..");
	}

	
	
	
	

	public void save(BankModel account) {

		System.out.println("acc is saved.");

		service.saveAccount(account);
	}

	public void allAccounts() {

		service.getAll();
	}

	public BankModel validateAccount(String accountHolder, int pin) {

		System.out.println("In Controller");
		return service.validateAccount(accountHolder, pin);
	}

}
