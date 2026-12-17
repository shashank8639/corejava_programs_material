package com.oops.classobject;

public class UseGun {

	public static void main(String[] args) {

		Gun g1 = new Gun("Pistol", 3);
		
		g1.brand = "Pistol";
		
		g1.bullets = 3;
		
		g1.fireGun();
		
		String military = "To destroy terrorists";
		
		Gun.use = military;
		Gun g2 = new Gun("Ak47", 2, military);
		
		g2.brand = "Ak47";
		g2.bullets = 1;
		
		g2.fireGun();
		
		
		Gun g3 = new Gun("M16", 4);
		
		g3.fireGun();
		
	}

}
