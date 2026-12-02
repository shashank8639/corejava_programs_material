package com.basics.loops.patterns;


public class Triangle {

	public static void main(String[] args) {

		int star = 0;
		
		for (int row=1; row <= 4; row++) {
			
			star++;
			
			for(int i=1; i <= star; i++) 
				System.out.print("*");
			
			System.out.println();
		}
	}

}
