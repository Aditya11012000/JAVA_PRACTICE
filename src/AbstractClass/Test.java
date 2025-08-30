package AbstractClass;

public class Test {

	public static void main(String[] args) {
		
	    	BankAccount b= new CurrentAccount(1234546546, 50000);
		//BankAccount b1 = new SavingAccount(1234657697, 35000);
		
//		b.accountDetails();
//		b1.accountDetails();
		
		b.withdrawAmount(20000);
//		b1.withdrawAmount(15000);
//		b1.withdrawAmount(1000);
//		
		
	}
}

