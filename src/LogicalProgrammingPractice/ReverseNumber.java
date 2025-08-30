package LogicalProgrammingPractice;

import java.util.Scanner;

public class ReverseNumber {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number");
	int num = sc.nextInt();
	int n=num;
	int rem;
	int reverse=0;
	while(n>0) {
		rem=n%10;
		reverse=reverse*10+rem;
		n=n/10;
	}
	
	System.out.println("Reverse number is "+reverse);
	
}
}
