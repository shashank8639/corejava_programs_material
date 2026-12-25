package com.abstraction.basic;

import java.util.Scanner;

public class ClosePayments {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1.UPI 2. Card");
		
		int choice = scanner.nextInt();
		
		if(choice==1) {
			payAmount(new UpiPayment());
			
		} else if(choice==2) {
			
			payAmount(new CardPayment());
		}
	}

	private static void payAmount(Payment payment) {
		
		payment.pay(2000);
	}

}
