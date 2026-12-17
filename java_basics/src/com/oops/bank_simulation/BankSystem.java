package com.oops.bank_simulation;

import java.util.Scanner;

public class BankSystem {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		BankAccount[] accounts = new BankAccount[4];
		accounts[0] =new BankAccount(1121, 1111, "Mohan", 3000);
				
		accounts[1] = new BankAccount(1131, 3333, "Krishna", 5000);
		accounts[2] = new BankAccount(1141, 4444, "Madhav", 6000);
		accounts[3] = new BankAccount(1151, 5555, "Roshan", 7000);
		
		boolean running = true;
		boolean stop = false;
		
		while (running) {

			System.out.println("=== Welcome to the Union Bank ===");
			System.out.println("Available Test Accounts: ");
			System.out.println("A/C: 1121 | Holder: Mohan | PIN: 1111 | Balance: ₹"+accounts[0].balance);
			System.out.println("A/C: 1131 | Holder: Krishna | PIN: 3333 | Balance: ₹"+accounts[1].balance);
			System.out.println("A/C: 1141 | Holder: Madhav | PIN: 4444 | Balance: ₹"+accounts[2].balance);

			System.out.println("A/C: 1151 | Holder: Roshan | PIN: 5555 | Balance: ₹"+accounts[3].balance);

			System.out.println("To exit app: -1");
			System.out.println("==================================");
			
			System.out.println("\n Enter your Account number");
			
			
			// enter acc num
			long accNumber = scanner.nextLong();
			
			if(accNumber==-1) {
				running = stop;
				continue;
			}
			
			BankAccount currentAccount = BankSystem.findAccount(accNumber, accounts);
			
			if(currentAccount==null) {
				System.out.println("Account number: "+accNumber+" is not in DB");
				System.out.println("Please provide valid accNumber \n");
				continue;
			}
			
			// enter pin
			boolean isAuthenticated = false;
			int attempts = 0;
			while (attempts < 3) {
				System.out.println("Enter your 4-digit PIN: ");
				int enteredPin = scanner.nextInt();
				
				if(currentAccount.validatePin(enteredPin)) {
					isAuthenticated = true;
					System.out.println("Login successful! Welcome, "+currentAccount.accHolder+".");
					break;
				} else {
					
					attempts++;
					System.out.println("Incorrect PIN. Attempts left: "+(3-attempts));
				}
			}
			
			
			if(!isAuthenticated) {
				System.out.println("Too many wront attempts. Try after 24 hours");
				
				//The user who attempted cannot try until other user completes transaction
				continue;
			}
			// acc details including transactions
			System.out.println("=== Welcome to the UNION BANK ===");
			currentAccount.showTransactions();
			
			//Menu for individoual acc holder
			
			int choice = 0;
			
			while(choice != 6) {
				BankSystem.menu(currentAccount);
				
				choice = scanner.nextInt();
				
				switch (choice) {
					case 1: {
						System.out.println("Current balance: "+currentAccount.balance);
						break;
					}
					case 2: {
						System.out.println("Enter deposit amount: ₹");
						double amount = scanner.nextDouble();
						currentAccount.deposit(amount);
						
						break;
					}
					case 3: {
						System.out.println("Enter withdrawal amount: ₹");
						double amount = scanner.nextDouble();
						currentAccount.withdrawAmt(amount);
						
						break;
					}
					case 4: {
						System.out.println("Enter receiver Acc number");
						long receiverAccNum = scanner.nextLong();
						
						BankAccount receiverAccount = BankSystem.findAccount(receiverAccNum, accounts);
						
						if(receiverAccount == null) {
							System.out.println("Receiver account not found");
							continue;
						}
						
						System.out.println("Enter amount to transfer: ");
						double sendAmt = scanner.nextDouble();
						
						currentAccount.sendMoney(receiverAccount, sendAmt);
						
						break;
					}
					case 5: {
						currentAccount.showTransactions();
						break;
					}
					case 6: {
						choice = 6;
						break;
					}
					default:
						System.out.println("Invalid choice. Try again");
				}
			}
			
			// while
			// 1.check 2. deposit 3. withdraw 4. sendMoney 5.show trans 6.logout
			
			
			
		}
		
		scanner.close();
	}

	private static void menu(BankAccount currentAccount) {

		System.out.println("\n ==== Union Bank Options ======");
		System.out.println("User: "+currentAccount.accHolder+" (A/C: "+currentAccount.accNumber+")");
		System.out.println("1. Check Balance");
		System.out.println("2. Deposit Money");
		System.out.println("3. Withdraw Money");
		System.out.println("4. Send money to another account");
		System.out.println("5. Show transactions");
		System.out.println("6. Logout \n");
		System.out.println("Enter choice: ");
		
	}

	private static BankAccount findAccount(long accNumber, BankAccount[] accounts) {

		for (int i = 0; i < accounts.length; i++) {
			
			if (accounts[i].accNumber == accNumber) {
				return accounts[i];
			}
		}
		
		return null;
	}

}
