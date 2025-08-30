package AbstractClass;

public class SavingAccount extends BankAccount{
	
	double taxAmt=50;
	
SavingAccount(long accNum, double bal){
	super(accNum,bal);
}

public void withdrawAmount(double amt) {
	balance= balance -(amt+taxAmt);
	System.out.println("Acoount type : - Saving Account");
	System.out.println("Remaining Balance = "+balance);
	System.out.println("Tax deducted :- "+taxAmt);
}
}
