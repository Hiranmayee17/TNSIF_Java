package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	int price=490;
	void print() {
		String msg = "Thank you for shopping";
		System.out.println("Message");
	}
 static String message = "welcome to cg coding center";
 
	public static void main(String[] args) {
		VariableDemo obj = new VariableDemo();
		System.out.println(obj.price);
		obj.print();
		System.out.println(message);
		// TODO Auto-generated method stub

	}

}
