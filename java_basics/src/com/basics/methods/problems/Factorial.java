package com.basics.methods.problems;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the num");
		int num = scanner.nextInt();
		
		// 5 ! = 5*4*3*2*1
		// 1*2*3*4*5
		// reserve = i * reserve
		//          =  1 * 1  (1)
		//          =  2 * 1  (2)
		//          =  3 * 2  (6)
		//			=  4 * 6  (24)
		//			=  5 * 24 (120)
		
		int reserve = 1;
		for(int i=1; i <= num; i++)
			reserve = i * reserve;
		
		System.out.println("factorial of "+num+" is "+reserve);
		
		scanner.close();
	}

}
