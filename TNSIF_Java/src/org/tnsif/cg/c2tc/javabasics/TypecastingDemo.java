package org.tnsif.cg.c2tc.javabasics;

public class TypecastingDemo {

	public static void main(String[] args) {
		//shopping cart
	
		int quantity =3;
		double pricePerItem =99.50;
		double totalPrice= quantity*pricePerItem;
		//Explicit casting
		
		double discount =10.75;
		int roundedDiscount= (int)discount;   //explicit
		
		double finalAmount=totalPrice=roundedDiscount;
		System.out.println("Items Bought:"+quantity);
		System.out.println("Price Per item:"+pricePerItem);
		System.out.println("Total price:"+totalPrice);
		System.out.println("Discount: "+discount);
		System.out.println("Rounded discount:"+roundedDiscount);
		System.out.println("Fibal Amount:"+finalAmount);
	}
		
}