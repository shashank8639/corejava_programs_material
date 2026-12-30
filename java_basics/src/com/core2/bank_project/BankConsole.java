package com.core2.bank_project;

import java.util.Scanner;

public class BankConsole {

	static Scanner scanner = new Scanner(System.in);
	static BankController controller = new BankController();
	
	public static void main(String[] args) {

		BankConsole.options();
		
	}

	private static void options() {

		boolean condition =true;
		while(condition) {
			
			System.out.println("1.Login 2. Register bank Account 3.Exit");
			
			int choice = BankConsole.scanner.nextInt();
			
			switch (choice) {
				case 1: BankConsole.login();
					    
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

	private static void register(Scanner scanner2) {

		controller.save(new BankModel(101, "Ravi", 3000, 120013557687l, 1432));
	}

	private static void login() {
		
		boolean isAdmin = false;
		
		boolean isLogged = false;
		int attempts = 0;
		
		while (attempts < 3) {
			BankModel account = controller.validateAccount(120014557687l, 1432);
			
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
