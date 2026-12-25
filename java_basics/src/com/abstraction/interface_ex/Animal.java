package com.abstraction.interface_ex;

public interface Animal {

	void sound();
}
interface Predator{
	void hunt();
}

interface Prey{
	void flee();
}
class Lion implements Animal, Predator{
	@Override
	public void sound() {
		System.out.println("Lion roars..");
	}
	@Override
	public void hunt() {
		System.out.println("Hunts the animals for food");
	}
}
class Hyenna implements Animal,Predator,Prey{
	@Override
	public void flee() {
		System.out.println("It flee away from large animals");
	}
	@Override
	public void hunt() {

		System.out.println("It hunts deer");
	}

	@Override
	public void sound() {
		System.out.println("It moors...");
	}
	
}



