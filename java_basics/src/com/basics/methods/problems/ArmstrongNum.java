package com.basics.methods.problems;

import java.util.Scanner;

public class ArmstrongNum {

	public static void main(String[] args) {

		
		// 153  -> an armstrong number
		// 1*1*1 (because total digits are 3
		// 1*1*1 + 5*5*5 + 3*3*3 = 1 + 125 +27 = 153
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the num");
		int num = scanner.nextInt();
		//1st step get count of digits
		int countDigits = countDigits(num);
		
		// 2nd step retrieve each digit with %10 and send to loop
		// for multiplication then it's product add to reserve
		int reserve = 0;
		// After using remainder remove the used digit from num
		// with /10
		// inorder to stop process validate with 0
		while(num != 0) {
			int remainder = num % 10;
			int value = 1;
			for(int i=0; i < countDigits; i++) {
				value = remainder * value;
			}
			reserve = reserve + value;
			num = num/10;
		}
		
		System.out.println(reserve);
		
	}

	private static int countDigits(int num) {
		int count=0;
		while (num !=0) {
			num = num/10;
			count++;
		}
		
		return count;
	}

}
