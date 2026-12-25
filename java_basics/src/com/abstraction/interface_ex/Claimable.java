package com.abstraction.interface_ex;

public interface Claimable {

	void submitClaim(double amount);
}

interface Renewable{
	
	void renewPolicy();
	
}
class HealthInsurance implements Claimable,Renewable {

	@Override
	public void renewPolicy() {
		System.out.println("Health insurance renewed");
	}

	@Override
	public void submitClaim(double amount) {
		System.out.println("Medical claim submitted: "+amount);
	}
}

class VehicleInsurance implements Claimable, Renewable{

	@Override
	public void renewPolicy() {
		System.out.println("Vehicle insurance is renewed");
	}

	@Override
	public void submitClaim(double amount) {
		System.out.println("Vehicle damage claim submitted: "+amount);
	}
}
