package org.tnsif.cg.c2tc.oops;

class Bank {
	void getLoanInterestRate() {
		System.out.println("Interest");
	}
	
}
	
class SBI1 extends Bank{
	void getLoanInterestRate(){
		System.out.println("SBI interest rate ? 8.5%");
	}

}
class HDFC extends Bank{
	void getLoanInterestRate() {
		System.out.println("HDFC interest rate ? 7.6%");
	}
}
public class MethodOverridingDemo{
	public static void main(String[] args) {
		SBI1 sbi=new SBI1();
		sbi.getLoanInterestRate();
		HDFC hdfc = new HDFC();
		hdfc.getLoanInterestRate();
		
	}
	
}
