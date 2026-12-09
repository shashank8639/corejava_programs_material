package com.basics.methods;

public class LoginOverloading {

	public static void main(String[] args) {


		login("admin", "admin123");
		login(9999999999L, "admin123");
	}
	
	private static void login(long mob, String password) {

		if(mob == 9999999999L && password.equals("admin123"))
			System.out.println("Welcome to Home page");
		else {
			System.out.println("Invalid credentials");
		}
	}

	private static void login(String username, String password) {

		if(username.equals("admin") && password.equals("admin123"))
			System.out.println("Welcome to Home page");
		else {
			System.out.println("Invalid credentials");
		}
		
	}

}
