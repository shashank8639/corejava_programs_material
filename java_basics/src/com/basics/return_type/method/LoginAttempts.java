package com.basics.return_type.method;

import java.util.Scanner;

public class LoginAttempts {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("The login validation gives only 3 attemps");
		
		int attempts = 0;
		
		int completed = 0;
		while (attempts < 3) {
			System.out.println("Enter the username: ");
			String username = scanner.next();
			
			System.out.println("enter the password: ");
			String password = scanner.next();
			
			boolean isLogged = login(username, password);
			
			if(isLogged) {
				System.out.println("Welcome to Home page");
				break;
			} else {
				System.out.println("Invalid credentials, try again !");
				attempts++;
				completed++;
			}
		}
		if(completed==3)
			System.out.println("all attempts failed");
		else {
			System.out.println("Share the posts");
		}
		
		scanner.close();
	}
		

	public static boolean login(String username, String password) {

		if(username.equals("apple") && password.equals("mango123"))
			return true;
		
		return false;
	}

}
