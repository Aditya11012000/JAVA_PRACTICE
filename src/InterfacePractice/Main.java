package InterfacePractice;

public class Main {

	public static void main(String[] args) {
         CurrentAccount c= new CurrentAccount();	
         c.TaxCalculation();
         
         SavingAccount s= new SavingAccount() ;
         s.TaxCalculation();
         
        Bank b= new SavingAccount();
        b.TaxCalculation();
	}

}
