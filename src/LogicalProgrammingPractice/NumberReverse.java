 package LogicalProgrammingPractice;

public class NumberReverse {

	public static void main(String[] args) {
		
	int num= 84673647;
	int rem;
	int reverse=0;
	
	while(num>0) {
		rem= num%10;
		num = num/10;
		reverse = reverse*10+ rem;
	}
	
		System.out.println(reverse);
		
	}
}
