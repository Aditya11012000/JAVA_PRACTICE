package LogicalProgrammingPractice;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		checkPrimeNumber();
//		printListOfPrimeNumbers();

	}

	//To check single number
	public static void checkPrimeNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		int count = 0;
		
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}
		if (count == 2) {
			System.out.println(num + " is a prime number.");
		}else {
			System.out.println(num + " is not prime number.");
		}
	}
	
	//To print list of prime numbers upto to given number.
	public static void printListOfPrimeNumbers() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		int count=0;
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.print(i+"   ");
			}
			count=0;
		}
	}
}
