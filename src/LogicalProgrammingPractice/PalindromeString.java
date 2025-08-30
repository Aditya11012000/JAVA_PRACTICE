package LogicalProgrammingPractice;

import java.util.Scanner;

public class PalindromeString {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter string");
	
	String s= sc.nextLine();
	
	String rev="";
	for(int i=s.length()-1; i>=0;i--) {
		rev = rev+s.charAt(i);
	}
	
	if(rev.equalsIgnoreCase(s)) {
		System.out.println("Given string is a palindrome");
	}
	else {
		System.out.println("Given string is not a palindrome");
	}
}
}
