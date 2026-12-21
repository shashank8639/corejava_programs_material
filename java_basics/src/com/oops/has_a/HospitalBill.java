package com.oops.has_a;

public class HospitalBill {

	//roomCharges, medicineCost,consulting&Treatment
	private double roomCharges;
	private double medicineCost;
	private double treatmentCost;
	public HospitalBill(double roomCharges, double medicineCost, double treatmentCost) {
		super();
		this.roomCharges = roomCharges;
		this.medicineCost = medicineCost;
		this.treatmentCost = treatmentCost;
	}
	
	public double calculateTotal() {

		return roomCharges + medicineCost + treatmentCost;
	}
}
