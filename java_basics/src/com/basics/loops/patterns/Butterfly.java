package com.basics.loops.patterns;

import java.util.Scanner;

public class Butterfly {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the n value: ");
		int n = scanner.nextInt();
		
		int star=0, space = 2*n-1;

		for(int row=1; row <= 2*n-1; row++) {
			
			if(row <= n) {
				star++;
				space -= 2;
			} else {
				star--;
				space += 2;
			}
			
			for (int i = 1; i <= star; i++)
				System.out.print("*");
			
			for (int i = 1; i <= space; i++)
				System.out.print(" ");
			
			for (int i = 1; i <= star; i++) {
				if(row==n && i == star)
					System.out.print(" ");
				else 
					System.out.print("*");
			}
				
			
			System.out.println();
			
		}
		
		
		
		
		scanner.close();
	}

}
