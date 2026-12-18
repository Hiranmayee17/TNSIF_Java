package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionDemo {

	public static void main(String[] args) throws IOException  {
		try {
			BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\rakes\\Downloads\\demo.txt"));
		     String data = " ";
			 while((data = br.readLine()) != null){
				 
				 System.out.println(data);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
			}

}
	
		