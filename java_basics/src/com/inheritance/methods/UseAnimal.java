package com.inheritance.methods;

class Animal{
	void sound() {
		System.out.println("Every animal has a sound");
	}
}

class Lion extends Animal{
	@Override
	void sound() {
		System.out.println("Lion roars...");
	}		
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog barks.....");
	}
}
public class UseAnimal {

	public static void main(String[] args) {

		Animal animal = new Lion();
		animal.sound();
		
		Animal animal2 = new Dog();
		animal2.sound();
	}

}
