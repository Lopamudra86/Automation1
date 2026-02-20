package Oopsconcept;

public class compiletimepolymerphsm {

	
	void mymethod(int a,int b){
		System.out.println("the value of a is "+a+"the value of b is "+b);
		
			
	}
	void mymethod(int a,int b,int c){
		System.out.println("the value of a is "+a+"the value of b is "+b+"the value of c is "+c);
		
	}
	void mymethod(String a,String b) {
		System.out.println(a+b);
		
		
	}
	public static void main(String[] args) {
		compiletimepolymerphsm obj=new compiletimepolymerphsm();
		obj.mymethod(2, 3);
		obj.mymethod(4, 5, 6);
		obj.mymethod("Java " ,  "Selenium");

	}

}
