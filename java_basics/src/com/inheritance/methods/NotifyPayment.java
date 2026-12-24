package com.inheritance.methods;

class Payment{
	void pay() {
		System.out.println("make a cash payment");
	}
}

class PhonePe extends Payment{
	@Override
	void pay() {
		System.out.println("make online payment with PhonePe");
	}
}

class Gpay extends Payment{
	@Override
	void pay() {
		System.out.println("make online payment with Gpay.");
	}
}

class AxisBank extends Payment{
	@Override
	void pay() {
		System.out.println("make payment with Axis online UPI");
	}
}
public class NotifyPayment {

	public static void main(String[] args) {

//		Payment payment = new Payment();
//		payment.pay();
//		System.out.println("===========");
//		payment = new PhonePe();
//		
//		payment.pay();
//		System.out.println("===========");
//		
//		payment = new Gpay();
//		payment.pay();
//		System.out.println("===========");
//		payment = new AxisBank();
//		
//		payment.pay();
		
		
		NotifyPayment.makePayment(new Payment());
		NotifyPayment.makePayment(new PhonePe());
		NotifyPayment.makePayment(new Gpay());
		NotifyPayment.makePayment(new AxisBank());
	}

	private static void makePayment(Payment payment) {

		payment.pay();
	}

}
