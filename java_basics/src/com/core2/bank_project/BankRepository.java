package com.core2.bank_project;

public class BankRepository {

	BankModel[] accounts = new BankModel[100];
	
	public void saveAccount(BankModel model) {

		System.out.println("=== Repos save method ===");
		System.out.println(model);
		System.out.println("Data is saved");
	}

	public void getAll() {
		loadAccounts();

		System.out.println("==== All registered accounts ===");
		int sno=0;
		System.out.println("S no | Account No. | Balance | Holder Name");
		for(BankModel model: accounts) {
			if(model == null) break;
			sno++;
			System.out.print(sno+" | ");
			System.out.print(model.getAccountNo()+" | ");
			System.out.print(model.getBalance()+" | ");
			System.out.println(model.getAccountHolder()+" |");
		}
	}

	private void loadAccounts() {

		accounts[0] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
		accounts[1] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
		accounts[2] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
		accounts[3] = new BankModel(101, "Kishan", 3000, 12367878345l, 1432);
	}

}
