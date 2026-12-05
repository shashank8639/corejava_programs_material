package com.basics.return_type.method;

public class LoginString {

	public static void main(String[] args) {

		System.out.println("shashank".equals("shashank67"));
		System.out.println("ravi".equals("ravi"));
		
		boolean isLogged = login("admin", "admin123");
		
		if(isLogged) {
			System.out.println("Welcome to Home page");
		} else {
			
			System.out.println("Invalid credentials");
		}
		
		
	}

	private static boolean login(String username, String password) {

		if(username.equals("admin@gmail.com") && password.equals("admin123"))
			return true;
		
		return false;
	}

}
