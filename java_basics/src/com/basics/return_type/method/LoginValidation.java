package com.basics.return_type.method;

public class LoginValidation {

	public static void main(String[] args) {


		//pass username && password and validate 
		// if both are matching send true otherwise false
		
		// inside login method make use of stored username && password
		// Note both username & password are numbers only
		
		// use relational operators and logical operator
		
		boolean isLogged = login(123, 5678);
		
		if(isLogged) {
			System.out.println("Welcome to Home page");
		} else {
			
			System.out.println("Invalid credentials");
		}
		
		
		
		
	}

	private static boolean login(int user, int password) {

		if(user == 1234 && password == 5678) {
			return true;
		}

		return false;
	}

}
