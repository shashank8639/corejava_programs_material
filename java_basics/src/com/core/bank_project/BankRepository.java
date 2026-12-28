package com.core.bank_project;

public class BankRepository {

	public void saveAccount(BankModel model) {

		System.out.println("=== Repos save method ===");
		System.out.println(model);
		System.out.println("Data is saved");
	}

}
