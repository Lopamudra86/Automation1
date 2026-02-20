package Oopsconcept;

public class Encapluslation2 {

	public static void main(String[] args) {
		Enclapsulation1 enc=new Enclapsulation1();
		//System.out.println(enc.age=30);
		//System.out.println(enc.name="Lopa");
		enc.setAge(30);
		enc.setName("Lopa");
		
		
		System.out.println("My name is "+enc.getName());
		System.out.println("my Age is"+enc.getAge());
		
		
		

	}

}
