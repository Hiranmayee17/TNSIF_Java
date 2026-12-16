package org.tnsif.cg.c2tc.finalkeyworddemonstration;

public class FinalOnVariable {

	public static void main(String[] args) {
		final String Bank_Name="ICICI Bank";
		final double Min_Balance=1000;
		final long accountNumber=1025480125;
		final String name="Sunil";
		double balance=5000;
		double withdrawAmount=2000;
		System.out.println("Bank : " + Bank_Name);
		System.out.println("Account No : "  + accountNumber);
		System.out.println("Account Name: "  + name);
		//withdraw
		if(balance-withdrawAmount>=Min_Balance) {
			balance=balance-withdrawAmount;
			System.out.println("Withdraw : " +withdrawAmount);
		}
		else {
			System.out.println("Insuffiecient Balance");
		}
		System.out.println("Balance : " + balance);
	}

}


