package com.core.bank_project;

import java.util.Scanner;

public class BankSystemController {

	static BankRepository repository;
	
	static {
		repository = new BankRepository();
	}
	
	public static void main(String[] args) {

		
		Scanner scanner = new Scanner(System.in);
		
		BankSystemController.bankMenu(scanner);
		
	}

	private static void bankMenu(Scanner scanner) {

		System.out.println("1.save 2.send money 3.show transactions 4.deposit 5.withdraw");
		System.out.println("Enter the choice:");
		int choice = scanner.nextInt();
		
		switch (choice) {
			case 1: BankSystemController.save();
				
				break;
	
			case 2: BankSystemController.sendMoney();
					break;
			
			case 3: BankSystemController.showTransactions();
					break;
			case 4: BankSystemController.deposit();
					break;
					
			case 5: BankSystemController.withdraw();
					break;
			default:
					System.out.println("Invalid choice");
				break;
		}
		
		scanner.close();
	}

	private static void withdraw() {

		System.out.println("Money is withdrawn..");
	}

	private static void deposit() {

		System.out.println("Money is deposited");
	}

	private static void showTransactions() {

		System.out.println("all transactions");
	}

	private static void sendMoney() {

		System.out.println("money transferred successfully");
	}

	private static void save() {

		System.out.println("acc is saved.");
	}

}
