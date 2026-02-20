package Oopsconcept;

interface Vechicle{
	void start();//abstractmethod
	void stop();
	
	default void fueltype(){
		System.out.println("Most vehicles use petrol or disel");
		
		
	}
	static void maintaince() {
		System.out.println("All vehicle should be sevice regularly");
	}
}	
class Car implements Vechicle{
	public void start() {
	System.out.println("car starts with keys");
	}
	public void stop() {
		System.out.println("car stops at red signal");
	}
	
}

public class Interfaceclasscar {

	
	public static void main(String[] args) {
	/*	Vechicle vec=new Car();
		vec.start();
		vec.stop();
		vec.fueltype();
		Vechicle.maintaince();*/


		Car obj=new Car();
		obj.start();
		obj.stop();
		obj.fueltype();
		Vechicle.maintaince();
		}
	}



