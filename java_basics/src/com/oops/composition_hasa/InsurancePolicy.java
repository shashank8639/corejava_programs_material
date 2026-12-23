package com.oops.composition_hasa;

public class InsurancePolicy {

	private int policyNumber;
	private String policyHolder;
	private CoverageDetails coverage;
	public InsurancePolicy(int policyNumber, String policyHolder,
			         double sumInsured,
			         double annualPremium,
			         double roomRentLimit) {
		super();
		this.policyNumber = policyNumber;
		this.policyHolder = policyHolder;
		this.coverage = new CoverageDetails(sumInsured, annualPremium, roomRentLimit);
	}
	
	public void displayPolicy() {

		System.out.println("Policy no: "+policyNumber);
		System.out.println("Policy holder: "+policyHolder);
		System.out.println("---  Coverage details ----");
		coverage.displayCoverage();
	}
}
