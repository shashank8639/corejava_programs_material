package com.basics.loops.number.patterns;

import java.util.Scanner;

public class ReverseNumTriangle {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();

		int space = -1;

		for (int row = 1; row <= n; row++) {

			space++;
			
			for (int i = 1; i <= space; i++)
				System.out.print(" ");
			
			for (int i = row; i <= n; i++)
				System.out.print(i + " ");

			System.out.println();
		}
		
		scanner.close();
	}

}
