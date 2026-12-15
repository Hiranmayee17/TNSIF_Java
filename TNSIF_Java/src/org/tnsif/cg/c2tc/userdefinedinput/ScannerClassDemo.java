package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerClassDemo {

	public static void main(String[] args) {	
		Scanner input=new Scanner(System.in);
		System.out.println("Enter yout name");
		String studentName=input.nextLine();
		System.out.println(studentName);
		System.out.println("enter your age");
		      int age=input.nextInt();	
		      System.out.println(age);
		      input.close();
		
	}
}
