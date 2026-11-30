package com.basics.atm_simulation;

import java.util.Scanner;

public class ATMSimulation {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int PIN = 5974;
		double balance = 12000;
		int attempts = 0;
		boolean loggedIn = false;
		
		while(attempts < 3) {
			System.out.println("Enter your Pin");
			
			int enteredPin = scanner.nextInt();
			
			if(enteredPin == PIN) {
				loggedIn = true;
				System.out.println("Login is successful");
				break;
			} else {
				attempts++;
				System.out.println("Incorrect PIN. Try Again!");
			}
		}
		
		if(!loggedIn) {
			System.out.println("Card is Blocked! Too many wrong attempts.");
			return;
		}
		
		System.out.println("========");
		
		int choice = 0;
		
		while(choice != 4) {
			
			System.out.println("1.Check balance 2. Deposit Bal 3.Withdraw 4. Exit");
			System.out.println("Enter the choice: ");
			
			choice = scanner.nextInt();
			
			if(choice==1){
				System.out.println("Balance: "+balance);
			} else if(choice==2) {
				System.out.println("Enter deposit amount:");
				double amount = scanner.nextDouble();
				if(amount > 0) {
					balance += amount;
					System.out.println("Deposited amount: "+amount);
					System.out.println("Final balance: "+balance);
				} else {
					System.out.println("Invalid amount");
				}
				
			} else if (choice==3) {
				System.out.println("Enter the amount to withdraw: ");
				double amount = scanner.nextDouble();
				if(amount <= 0) {
					System.out.println("Invalid amount");
				} else if(amount > balance) {
					System.out.println("Insufficient funds");
				} else if (amount % 100 != 0) {
					System.out.println("Enter the amount in multiples of 100 or 500");
				} else {
					
					balance -= amount;
					System.out.println("withdrawn amount: "+amount);
					System.out.println("Remaining balance: "+balance);
				}
				
			} else {
				System.out.println("Invalid Choice");
			}
			System.out.println();
			System.out.println("========");
		}
		
		System.out.println("App is exited.");
		System.out.println("Thanks for visiting us.");
		scanner.close();
		
		
		
	}

}
