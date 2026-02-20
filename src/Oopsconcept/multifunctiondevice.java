package Oopsconcept;

public interface multifunctiondevice extends print,scan{
	void faxdocument();
	
	

}
class multipleintheritance implements multifunctiondevice{
	public void printdocument() {
		System.out.println("i can printdocument");
		
	}
	public void scandocument() {
		System.out.println("i can scandoument");
	}
	public void faxdocument() {
		System.out.println("i can faxdocument");
	}
	public static void main(String[] args) {
		multipleintheritance mul=new multipleintheritance();
		mul.printdocument();
		mul.scandocument();
		mul.faxdocument();
	}
}