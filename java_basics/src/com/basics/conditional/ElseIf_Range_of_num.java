package com.basics.conditional;

import java.util.Scanner;

public class ElseIf_Range_of_num {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the num: ");
		
		int num = scanner.nextInt();
		
		if(num < 5) {
			
			System.out.println("The num: "+num+" is below the range.");
		} else if (num >= 5 && num <= 15) {
			
			System.out.println("The num: "+num+" is in the range.");
		} else {
			
			System.out.println("The num: "+num+" is above the range.");
		}
	}

}
