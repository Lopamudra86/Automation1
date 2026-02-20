package Oopsconcept;

import org.openqa.selenium.json.StaticInitializerCoercer;

public class puppy extends Dog {
void weep() {
 System.out.println("puppy is weeping");
}
 
 public static void main(String[] args){
	 
 puppy obj1=new puppy();
 obj1.weep();
 obj1.eat();
 obj1.bark();
 

}
}
