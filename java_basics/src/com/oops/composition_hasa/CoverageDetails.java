package com.oops.composition_hasa;

public class CoverageDetails {

	private double sumInsured;
	private double annualPremium;
	private double roomRentLimit;
	public CoverageDetails(double sumInsured, double annualPremium, double roomRentLimit) {
		super();
		this.sumInsured = sumInsured;
		this.annualPremium = annualPremium;
		this.roomRentLimit = roomRentLimit;
	}
	
	public void displayCoverage() {

		System.out.println("Sum Insured: "+sumInsured);
		System.out.println("Annual premium: "+annualPremium);
		System.out.println("Room rent limit: "+roomRentLimit);
	}
}
