package project1;

public class Lifo {
	static Lifo var= new Lifo();
	static void method1() {
		method2();
		System.out.println("method1 called");
	}
	static void method2() {
		var.method3();
		System.out.println("method2 called");
	}
	void method3() {
		method4();
		System.out.println("instance method called");
		Method5();
	}
	void method4() {
		
		System.out.println("instance method called1");
		
	}
	static void Method5() {
		System.out.println("method 3 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		System.out.println("main method ended");
		// TODO Auto-generated method stub

	}

}
