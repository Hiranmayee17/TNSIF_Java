package org.tnsif.cg.c2tc.collections;
import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> Stackobj=new Stack<>();
		Stackobj.push("Type A");
		Stackobj.push("Type B");
		Stackobj.push("Delete C");
		System.out.println("Stack :"+Stackobj);
		System.out.println("Peek :"+Stackobj.peek());
		System.out.println("Remove the element :"+Stackobj.pop());
		System.out.println("Remove the element :"+Stackobj.pop());
		System.out.println("Remaining :"+Stackobj);
		System.out.println("Is stack empty :" +Stackobj.isEmpty());
		
	}

}
