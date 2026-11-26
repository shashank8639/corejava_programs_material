package com.basics.conditional;

import java.util.Scanner;

public class IfElseBlocks {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the age for License & vote: ");
		
		int age = scanner.nextInt();
		
		if(age >= 18) {
			
			System.out.println("Eligible for Driving license & vote.");
		} else {
			
			System.out.println("Not eligible because Less than 18");
		}
		
		System.out.println("========================");
		
		System.out.println("== Checking num is +ve or -ve");
		
		System.out.println("Enter the value: ");
		int num = scanner.nextInt();
		
		if(num >= 0) {
			
			System.out.println("The num: "+num+" is positive");
		} else {
			
			System.out.println("The num: "+num+" is negative");
		}
		
		
		
		
		
		scanner.close();
	}

}
