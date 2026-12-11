package org.tnsif.cg.c2tc.oops;

class BankAccount2
{
	double balance=20000;
	void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Deposit Successfull");
			
		}
		else {
			System.out.println("Invalid amount");
			
		}
	}


class SavingAccoount extends BankAccount2
{
	void calculateInterest() {
		double interest=balanace*5/100;
	}
}


class CurrentAccount extend BankAccount2
{
	void withDraw(double amount) {
		double  overdraftLimit=10000;
		if(amount <=balance+overdraftLimit) {
			balance=balance-amount;
			System.out.println("withdRaw successfull");
			System.out.printl("balance:"+balance);
		}
		else {
			System.out.println("overdraft limit exceeded");
		}
			
		}
		
	}

public class HierarchicalInheritanceDemo {

	public static void main(String[] args) {
		SavingAccount savings=new SavingAccount();
		savings.deposit(10000);
		savings.calculateInterest();
		
		CurrentAccount current=new CurrentAccount();
		current.deposit(20000);
		current.withDraw(200);

	}

}

