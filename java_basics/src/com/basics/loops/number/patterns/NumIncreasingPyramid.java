package com.basics.loops.number.patterns;

import java.util.Scanner;

public class NumIncreasingPyramid {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();

		int num = 0;
		
		for (int row = 1; row <= n; row++) {

			num++;
			
			for (int i = 1; i <= num; i++)
				System.out.print(i+" ");
			
			System.out.println();
		}
			
	}

}
