package LogicalProgramms_Array;

import java.util.Arrays;

public class FindLargestAndSmallestNumber {
public static void main(String[] args) {
	int [] userArray = {3,565,6,8,645,4,4467,7,53,67,67,834,13, 356, 24};

	findLargestNumber(userArray);
	findSecondLargestNumber(userArray);
	
	findSmallestNumber(userArray);
	findSecondSmallestNumber(userArray);
}

//To find Largest element of array
public static void findLargestNumber(int [] arr) {
	Arrays.sort(arr);
	System.out.println("The largest number is "+arr[arr.length-1]);
}
//To find Second Largest number of array
public static void findSecondLargestNumber(int[] arr) {
	Arrays.sort(arr);
	System.out.println("The second largest number is "+arr[arr.length-2]);
}

// To find the Smallest number
public static void findSmallestNumber(int [] arr) {
	Arrays.sort(arr);
	System.out.println("The smallest number is "+arr[0]);
}

//To find the Second Smallest number
public static void findSecondSmallestNumber(int [] arr) {
	Arrays.sort(arr);
	System.out.println("The second smallest number is "+arr[1]);
}
}
