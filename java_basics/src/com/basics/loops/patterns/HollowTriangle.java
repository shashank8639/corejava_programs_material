package com.basics.loops.patterns;

import java.util.Scanner;

public class HollowTriangle {

	public static void main(String[] args) {

		
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();

		int space = n, star = -1;
		
		for (int row = 1; row <= n; row++) {

			space--;
			star += 2;
			
			for (int i = 1; i <= space; i++)
				System.out.print(" ");
			
			for (int i = 1; i <= star; i++) {
				if(row > 1 && row < n) {
					if(i > 1 && i < star)
						System.out.print(" ");
					else 
						System.out.print("*");
				} else {
					System.out.print("*");
				}
			}

			System.out.println();
		}
	}

}
