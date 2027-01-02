package com.core4.bank_prj;

import java.util.Scanner;

public class BankConsole {

	static Scanner scanner = new Scanner(System.in);
	static BankController controller = new BankController();
	
	public static void main(String[] args) {

		BankConsole.menu();
		
		
	}

	private static void menu() {

		boolean condition =true;
		while(condition) {
			
			System.out.println("1.Login 2. Register bank Account 3.Exit");
			
			int choice = BankConsole.scanner.nextInt();
			
			switch (choice) {
				case 1: BankConsole.login(scanner);
					    
						break;
						
				case 2: BankConsole.register(scanner);
					    System.out.println("Acc registered successfully");
						break;
						
				case 3: System.out.println("App is shutdown.");
						condition = false;
						
				        break;
			default:
				System.out.println("Invalid choice");
				
			}
		}
		
		System.out.println("Thank you! Visit us again.");
		scanner.close();
	}

	private static void register(Scanner scanner) {

		scanner.nextLine();
		System.out.println("Enter the Account holder name:");
		String name = scanner.nextLine();
		
		System.out.println("Enter the first deposit:");
		double balance = scanner.nextDouble();
		
		BankModel account = new BankModel();
		account.setAccountHolder(name);
		account.setBalance(balance);
		
		controller.save(account);
	}

	private static void login(Scanner scanner) {
		
		
		
		boolean isAdmin = false;
		
		boolean isLogged = false;
		int attempts = 0;
		
		
		
		
		while (attempts < 3) {
			System.out.println(" In console ");
			scanner.nextLine();
			System.out.println("Enter the username:");
			String name = scanner.nextLine();
			
			System.out.println("Enter the pin:");
			int pin = scanner.nextInt();
			BankModel account = controller.validateAccount(name, pin);
			
			controller.setCurrentAccount(account);
			if(account != null) {
				isLogged = true;
				isAdmin = account.isAdmin();
				break;
			}
				
			attempts++;
		}
		
		if (attempts>2) {
			System.out.println("Too many attemts , Try again after 24hours.");
			return;
		}
		
		System.out.println("Login successful");
		if(isLogged && isAdmin) {
			
			controller.allAccounts();
			
		} else {
			controller.bankMenu(scanner);
		}
		
	}

}
