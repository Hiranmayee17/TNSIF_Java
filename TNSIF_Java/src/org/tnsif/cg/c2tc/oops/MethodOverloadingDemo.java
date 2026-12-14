package org.tnsif.cg.c2tc.oops;


class shopbill{
	double calculatebill(double price) {
		return price;
	}
	double calculatebill(double price,int quantity) {
		return price* quantity;
	}
	double calculatebill(double price,int quantity,double discountpercent) {
		double total=price*quantity;
		return total-(total-discountpercent/100);
	}
}
public class MethodOverloadingDemo {

	public static void main(String[] args) {
		shopbill shopbill=new shopbill();
		System.out.println("single item bill :"+shopbill.calculatebill(100));
		System.out.println("bill for 3 items :"+shopbill.calculatebill(100,3));
		System.out.println("bill with 10% discount :"+shopbill.calculatebill(100,3,10));

	}

}
