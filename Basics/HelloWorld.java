package Basics;
public class HelloWorld {

	public static void main(String[] args) {
		System.out.println("Hello World");
	}

	static {
		System.out.println("static block 2");
	}

	static {
		System.out.println("static block 1");
	}

}