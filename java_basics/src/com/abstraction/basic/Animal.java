package com.abstraction.basic;

public abstract class Animal {

	abstract void sound();
	
	void eat() {
		
	}
}
abstract class Predator{
	abstract void hunt();
}


class Lion extends Animal{
	@Override
	void sound() {
		System.out.println("Lion roars");
	}
}

class Rabbit extends Animal{
	@Override
	void sound() {
		System.out.println("Rabbit squeaks..");
	}
}