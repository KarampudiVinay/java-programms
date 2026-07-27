package project1;

public class Blocks {
	static int a=10;
	
	static {
		
		System.out.println("static block called 1");
	}

	public static void main(String[] args) {
		
		System.out.println("Main method started"+a);
		// TODO Auto-generated method stub

	}
	static {
		
		System.out.println("static block called");
	}
}
