package org.tnsif.cg.c2tc.finalkeyworddemonstration;


final class AadharCard
{
	long aadharNumber=235263748L;
	String name="Ravi Kumar";
	String dob="15-08-2026";
	
	void display()
	{
		System.out.println("Aadhar "+aadharNumber);
		System.out.println("Name "+name);
		System.out.println("DOB "+dob);
	}
}
//class NewAadhar extends AadharCard
//{ If I remove will get output because final can't extend
	
//}


public class FinalOnClass {

	public static void main(String[] args) {
		AadharCard obj = new AadharCard();
		obj.display();
		

	}

}
