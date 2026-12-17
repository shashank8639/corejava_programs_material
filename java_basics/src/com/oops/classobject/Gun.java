package com.oops.classobject;

public class Gun {

	String brand;
	int bullets;
	static String use = "Shoot to Protect";
	
	public Gun(String brand, int bullets) {

		this.brand = brand;
		this.bullets = bullets;
		
	}
	
	public Gun(String brand, int bullets, String use) {

		this.brand = brand;
		this.bullets = bullets;
		Gun.use = use;
	}
	
	public void fireGun() {

		System.out.println("Def behavior to use gun: "+Gun.use);
		System.out.println("Brand: "+this.brand);
		
		for (int i = 0; i < this.bullets; i++) {
			System.out.println("shoot...");
		}
	}
}
