package Oopsconcept;


abstract class Animal1 {
	abstract void sound();
	void sleep(){
		System.out.println("Animal makes the sound");
	}	
	}	
	
	class Dog1 extends Animal1{
		void sound() {
			System.out.println("Dog make sound");
		
		}	
	}

public class AbstractAnimal {
	public static void main(String[] args) {
		Animal1 ani=new Dog1();
		ani.sleep();
		ani.sound();
		
	}	
		
	}


