package LogicalProgrammingPractice;

import java.util.Scanner;

public class PalindromeNumber {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number");
	
	int num =sc.nextInt();
	int n=num;
	int rev=0;
	int temp;
	
	while(n>0) {
		temp=n%10;
		n=n/10;
		rev= rev*10+temp;
	}
	if(rev==num) {
		System.out.println("Given number is palindrome number");
	}
	else {
		System.out.println("Given number is not a palindrome number");
	}
}
}
