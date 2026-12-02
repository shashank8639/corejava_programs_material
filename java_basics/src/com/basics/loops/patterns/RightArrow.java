package com.basics.loops.patterns;

import java.util.Scanner;

public class RightArrow {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();
		
		int star = 0;

		for (int row = 1; row <= 2*n-1; row++) {

			if(row <= n) {
				star++;
			} else {
				star--;
			}

			for (int i = 1; i <= star; i++)
				System.out.print("*");

			System.out.println();
		}
	}

}
