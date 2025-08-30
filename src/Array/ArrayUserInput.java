package Array;

import java.util.Scanner;

public class ArrayUserInput {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter Numbers");
int [] arr = new int[5];
for (int i = 0; i < arr.length; i++) {
	arr[i] = sc.nextInt();
}

System.out.println("\nElements of Array\n");
for (int i = 0; i < arr.length; i++) {
	System.out.print(arr[i] +"   ");
}
	}

}
