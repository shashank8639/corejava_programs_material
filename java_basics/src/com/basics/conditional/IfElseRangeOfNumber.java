package com.basics.conditional;

import java.util.Scanner;

public class IfElseRangeOfNumber {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Number: ");
		
		int num = scanner.nextInt();
		
		if(num >= 5 && num <= 15) {
			
			System.out.println("The num: "+num+" is in range");
		} else {
			
			System.out.println("The num: "+num+" is not in range");
		}
	}

}
