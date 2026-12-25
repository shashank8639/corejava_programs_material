package com.inheritance.part2_methods;

class Animal {
	void sound() {
		System.out.println("Every animal has sound");
	}
}
class Lion extends Animal{
	int power = 1000;
	void hunt() {
		System.out.println("Lion hunts other animals for meat");
	}
}
class Rabbit extends Animal{
	void flee() {
		System.out.println("Rabbit eats grass runs away from cruel animals");
	}
}
public class AccessSubClass {
	public static void main(String[] args) {

		Animal animal1 = new Lion(); //upcasting
		
		animal1.sound();
		
		//check the type of object 
		Lion lion = (Lion) animal1; //downcasting
		lion.hunt();
		System.out.println(lion.power);
		
		System.out.println("=== Checking reference variable ====");
		
		System.out.println(animal1 instanceof Lion);// true
		
		System.out.println(animal1 instanceof Rabbit); //false
//		Rabbit rabbit = (Rabbit) animal1; //no error in line but creates Runtime error
		
		// before performing narrow reference use 'instanceof' keyword
		accessFeaturesOfAnimal(animal1);
		
	}
	private static void accessFeaturesOfAnimal(Animal animal) {

		if(animal instanceof Lion) {
			Lion lion = (Lion) animal;	
			lion.hunt();
			System.out.println(lion.power);
		} else if(animal instanceof Rabbit) {
			Rabbit rabbit = (Rabbit) animal;
			
			rabbit.flee();
		}
	}

}
