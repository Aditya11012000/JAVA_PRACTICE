package LogicalProgrammingPractice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class AnagramString {

	public static void main(String[] args) {
	
String s1="silent";
String s2="listen";
		
String [] arr1= s1.split("");
String [] arr2 = s2.split("");
Arrays.sort(arr1); 
Arrays.sort(arr2);

boolean b=Arrays.equals(arr1, arr2);
if(b==true) {
	System.out.println("String is anagram");
}
else {
	System.out.println("String is not anagram");
}

	}
	

}
