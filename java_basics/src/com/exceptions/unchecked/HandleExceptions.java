package com.exceptions.unchecked;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {

		System.out.println("=== Example 1 of nums ===");
		
		Scanner scanner= new Scanner(System.in);
		
		System.out.println("Enter value for a: ");
		int a = scanner.nextInt();
		System.out.println("Enter value for b: ");
		int b = scanner.nextInt();
		
		try {
			System.out.println(a/b+" is output of a/b");
			
		} catch (ArithmeticException e) {
			System.out.println("Don't divide any no. by zero");
			System.out.println(e.getMessage());
		}
		System.out.println("=== String index exception ===");
		
		String str = scanner.next();
		try {
			System.out.println(str.charAt(6)+" is at index 6");
			
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("Don't access char with index which is not present");
			System.out.println(e.getMessage());
		}
		
		scanner.close();
		System.out.println("=== End ===");
		
		
	}

}
