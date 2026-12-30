package com.core2.bank_project;

import java.util.Scanner;

public class BankController {

	BankRepository repository;
	
	{
		repository = new BankRepository();
		System.out.println("Repository object is created");
	}

	public void bankMenu(Scanner scanner) {

		System.out.println("1.send money 2.show transactions 3.deposit 4.withdraw");
		System.out.println("Enter the choice:");
		int choice = scanner.nextInt();
		
		switch (choice) {
	
			case 1: this.sendMoney();
					break;
			
			case 2: this.showTransactions();
					break;
			case 3: this.deposit();
					break;
					
			case 4: this.withdraw();
					break;
			default:
					System.out.println("Invalid choice");
				break;
		}
		
		
	}

	private void withdraw() {

		System.out.println("Money is withdrawn..");
	}

	private void deposit() {

		System.out.println("Money is deposited");
	}

	private void showTransactions() {

		System.out.println("all transactions");
	}

	private void sendMoney() {

		System.out.println("money transferred successfully");
	}

	public void save(BankModel account) {

		System.out.println("acc is saved.");
		
		repository.saveAccount(account);
	}

	public void allAccounts() {

		repository.getAll();
	}

	public BankModel validateAccount(long accNo, int pin) {

		BankModel account = new BankModel();
//		account.setAdmin(true);
		
		return account;
//		return accNo == 120013557687l && pin == 1432;
	}

}
