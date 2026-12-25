package com.abstraction.interface_ex;

public class JungleAnimals {

	public static void main(String[] args) {

		Predator predator = new Lion();
		
		predator.hunt();
		
		
		predator = new Hyenna();
		
		predator.hunt();
		
		Prey prey = new Hyenna();
		
		prey.flee();
	}

}
