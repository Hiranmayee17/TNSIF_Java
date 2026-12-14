package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class paymentsMethod{
	void makepayment() {
		System.out.println("processing payment");
	}
	
}

class creditcard extends paymentsMethod{
	void swipecard() {
		System.out.println("swiping the card");
	}
	
}

class paypal extends paymentsMethod{
	void loginTopaypal() {
		System.out.println("logging into paypal");
	}
}

public class InstanceOfDemo2 {

	public static void main(String[] args) {
		paymentsMethod payment =new paymentsMethod();
		payment=new paypal();
		if(payment instanceof creditcard) {
			creditcard cc=(creditcard)payment;
			cc.swipecard();
		}else if(payment instanceof paypal) {
			
			paypal pp=(paypal)payment;
			pp.loginTopaypal();
				
		}
	}
}

