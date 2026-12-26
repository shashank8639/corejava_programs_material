package com.exceptions.custom;

import java.util.Scanner;

class DemoException extends RuntimeException {
	
}
public class UseCustomException {
	public static void main(String[] args) {


		System.out.println("== Raising an exception explicitly ===");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the value for a: ");
		int a = scanner.nextInt();
		if(a == 0)
			throw new RuntimeException("if value a = 0 exception thrown");
		
		//custom exception-> declare a class make it subclass for existing exception
		System.out.println("enter the value: ");
		String string = scanner.next();
		
		if(string.equals("create"))
			throw new DemoException();
		
		System.out.println("==== end ====");
	}

}
