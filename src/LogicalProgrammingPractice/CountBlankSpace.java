package LogicalProgrammingPractice;

import java.util.Scanner;

public class CountBlankSpace {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string");
		String s = sc.nextLine();
		countSpace(s);
	}

	public static void countSpace(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				count++;
			}
		}
		System.out.println(count);
	}
}
