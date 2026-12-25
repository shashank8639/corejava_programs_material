package com.abstraction.interface_ex;

public class UseInsurance {

	public static void main(String[] args) {
		
		HealthInsurance h = new HealthInsurance();
		
		h.submitClaim(50000);
		h.renewPolicy();
	}

}
