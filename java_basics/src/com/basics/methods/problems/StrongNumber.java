package com.basics.methods.problems;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the num");
		int num = scanner.nextInt();
		
		int num2 = num;
		int answer = 0;
		while (num !=0) {

			int remainder = num % 10;
			
			answer = factorial(remainder) + answer;
			
			num = num/10;
		}
		
		if(answer == num2)
			System.out.println("The strong num: "+answer);
		else {
			System.out.println("Not a strong num: "+answer);
		}
		
		
		scanner.close();
	}

	private static int factorial(int remainder) {
		int reserve = 1;
		for (int i = 1; i <= remainder; i++) {
			reserve = i * reserve;
		}
		
		return reserve;
	}

}
