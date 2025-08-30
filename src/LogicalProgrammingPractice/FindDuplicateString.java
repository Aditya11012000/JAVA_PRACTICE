package LogicalProgrammingPractice;

public class FindDuplicateString {
public static void main(String[] args) {
	String [] userArray= {"Mumbai","Delhi","Pune","Noida","Akola","Pune","Mumbai"};
	findDuplicateString(userArray);
}

public static void findDuplicateString(String[] arr) {
	System.out.println("Duplicate values in an array : ");
	for(int i=0;i<arr.length;i++) {
		for(int j=i+1; j<arr.length;j++) {
			if(arr[i].equals(arr[j])) {
				System.out.println(arr[i]);
			}
		}
	}
}
}
