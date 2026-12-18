package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {

	public static void main(String[] args) {
		int age=15;
		
		if(age<10) {
			throw new ArithmeticException("you are not eligible");
		}
		else {
			System.out.println("You are eligible");
		}
	}
}
