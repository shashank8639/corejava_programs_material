package com.basics.loops.patterns;

import java.util.Scanner;

public class LeftHalfPyramid {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();

		int star = 0, space = n;
		
		for (int row = 1; row <= n; row++) {

			space--;
			star++;
			for (int i = 1; i <= space; i++)
				System.out.print(" ");
			
			for (int i = 1; i <= star; i++)
				System.out.print("*");

			System.out.println();
		}
	}

}
