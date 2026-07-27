package project1;

public class Call {
	
	//instance method
	void print() {
		System.out.println("iam vinay");
	}
	//static instance method
	static void name() {
		
		System.out.println("from SNIST");
	}

	public static void main(String[] args) {
		// static main method.
		System.out.println("main method started");
		name();
		Call y= new Call();
		y.print();
		System.out.println("main method ended");
		// TODO Auto-generated method stub

	}

}
