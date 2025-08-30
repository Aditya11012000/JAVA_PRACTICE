package LogicalProgrammingPractice;

import java.util.Scanner;

public class RemoveVowelsFromString {
public static void main(String[] args) {
	Scanner sc = new  Scanner(System.in);
	System.out.println("Enter string");
	String s = sc.nextLine();
	String s1="";
	
	for(int i=0; i<s.length();i++) {
		if(s.charAt(i)=='a' ||s.charAt(i)=='o' ||s.charAt(i)=='i' ||s.charAt(i)=='o' ||s.charAt(i)=='u') {
			continue;
		}
		else {
			s1=s1+s.charAt(i);
		}
	}
	System.out.println(s1);
}
}
