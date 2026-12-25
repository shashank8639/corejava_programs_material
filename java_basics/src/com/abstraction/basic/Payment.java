package com.abstraction.basic;

public abstract class Payment {

	abstract void pay(double amount);
}

class UpiPayment extends Payment{
	@Override
	void pay(double amount) {
		System.out.println("Upi payment: "+amount);
	}
}

class CardPayment extends Payment{
	@Override
	void pay(double amount) {
		System.out.println("Card payment: "+amount);
	}
}