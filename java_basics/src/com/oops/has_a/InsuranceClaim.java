package com.oops.has_a;

public class InsuranceClaim {

	private int claimId;
	private double coverageLimit;
	private HospitalBill bill;
	
	public InsuranceClaim(int claimId, double coverageLimit, HospitalBill bill) {
		super();
		this.claimId = claimId;
		this.coverageLimit = coverageLimit;
		this.bill = bill;
	}
	
	
	public void calculateClaim() {

		double total = bill.calculateTotal();
		if(total <= coverageLimit) {
			//claime paid entire bill
		} else {
			
			//only coverage limit is applied remaining has to be paid
		}
		
	}
}
