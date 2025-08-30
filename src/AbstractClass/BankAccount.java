package AbstractClass;

public  abstract class BankAccount {

long accountNumber; 
double balance;

BankAccount(long accNum, double bal)
{
	this.accountNumber=accNum;
	this.balance=bal;
}

public abstract void withdrawAmount(double amt);

public void accountDetails() {
	System.out.println("******Account Details ******");
	System.out.println("Account Number :- "+ accountNumber);
	System.out.println("Account Balance :- "+ balance);
}
}
