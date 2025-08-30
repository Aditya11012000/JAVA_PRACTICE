package LogicalProgrammingPractice;

import java.util.Scanner;

public class Factorial {
public static void main(String[] args) {
//System.out.println(calculateFactorial());
	calculateFactorial();
}

public  static long calculateFactorial() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number");
	int num=sc.nextInt();
	long fact=1;
	for(int i=num; i>0;i--) {
		fact=fact*i;
	}
	System.out.println("The factorial of "+num+" is "+fact+".");
	return fact; 
}
}
