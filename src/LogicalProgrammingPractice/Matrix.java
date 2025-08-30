package LogicalProgrammingPractice;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter row");
		int row= sc.nextInt();
		System.out.println("Enter Column");
		int col= sc.nextInt();
		System.out.println("Enter number to print");
		int num= sc.nextInt();
		
		for(int i=1; i<=row; i++) {
			for(int j=1; j<=col; j++) {
				System.out.print(num);
			}
			System.out.println();
		}
	}
}
