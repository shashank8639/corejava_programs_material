package com.basics.conditional;

import java.util.Scanner;

public class Switch_examples {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1.Dosa 2.Idli  3.Puri ");
		System.out.println("Enter the choice: ");
		
		int choice = scanner.nextInt();
		
		switch (choice) {
		
		case 1:	System.out.println("Dosa");
			
			     break;
			
		case 2:   System.out.println("Idli");
					break;

		case 3: System.out.println("Puri");

				 break;
				 
		default:  System.out.println("Invalid choice");
		}
		
		System.out.println("=============================== ");
		System.out.println("1.Save 2.Retrieve By Id  3.RetrieveALL ");
		System.out.println("Enter the choice: ");
		
		
        choice = scanner.nextInt();
		
		switch (choice) {
		
		case 1:	System.out.println("Data is saved");
			
			     break;
			
		case 2:   System.out.println("Data is retreived by Id");
					break;

					
		case 3:  System.out.println("All data is retrieved");

				 break;
				 
		default:  System.out.println("Invalid choice");
		}
		
	}

}
