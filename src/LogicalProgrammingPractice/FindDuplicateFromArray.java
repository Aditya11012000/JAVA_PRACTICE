package LogicalProgrammingPractice;

import java.util.Scanner;

public class FindDuplicateFromArray {
	public static void main(String[] args) {
		int[] userArray = { 3, 4, 5, 72, 3, 7, 43, 2, 34, 5, 5, 3, 543, 45, 6, 76 };
		findDuplicateValues(userArray);

	}

	public static void findDuplicateValues(int[] arr) {

		System.out.print("Duplicate numbers are  ");
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.print(arr[i] + "  ");
				}
			}
		}
	}

}
