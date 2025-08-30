package AbstractClass;

public  class CurrentAccount extends BankAccount {

	double taxAmt=100;
	
CurrentAccount(long accNum, double balance){
	super(accNum,balance);
}
 
public void withdrawAmount(double amt) {
	balance = balance-(amt+taxAmt);
	System.out.println("Acoount type: - Current Account");
	System.out.println("Remaining balance = "+ balance);
	System.out.println("Tax deducted :- "+taxAmt);
}
	
}
