package com.oops.composition_hasa;

public class ClaimInsuranceCoverage {

	public static void main(String[] args) {
		
		InsurancePolicy p1 = new InsurancePolicy(1011, "Nikhil", 500000, 12000, 5000);
		
		p1.displayPolicy();
		
		InsurancePolicy p2 = new InsurancePolicy(1002, "Shiva", 1000000, 20000, 9000);
		
		p2.displayPolicy();
	}
}
