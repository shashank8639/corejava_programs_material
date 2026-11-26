package com.basics.conditional;

import java.util.Scanner;

public class IfBlocks {

	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int num = scanner.nextInt();
		
		if(num >= 0)
			System.out.println("The num: "+num+" is positive");
		
		
		//Consider a ticket of movie Theatre
		
		System.out.println("Enter the amount to buy ticket: ");
		
		int money = scanner.nextInt();
		
		if(money >= 100)
			System.out.println("Watch the show");
		
	}
}
