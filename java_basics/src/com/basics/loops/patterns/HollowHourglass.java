package com.basics.loops.patterns;

import java.util.Scanner;

public class HollowHourglass {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();

		int star = 2*n+1, space = -1;

		for (int row = 1; row <= 2*n - 1; row++) {

			if (row <= n) {
				star -= 2;
				space++;
			} else {
				star += 2;
				space--;
			}

			for (int i = 1; i <= space; i++)
				System.out.print(" ");

			for (int i = 1; i <= star; i++) {
				if(row==1 || row == 2*n-1) {
					System.out.print("*");
				} else {
					if(i==1 || i==star) {
						System.out.print("*");
					} else {
						System.out.print(" ");
					}
				}
			}

			System.out.println();

		}

		scanner.close();
	}

}
