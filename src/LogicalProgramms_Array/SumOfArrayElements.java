package LogicalProgramms_Array;

public class SumOfArrayElements {
public static void main(String[] args) {
	
	int arr[]= {4,54,67,4,2,8,42,3,5};
	
int sum=0;
for (int i = 0; i < arr.length; i++) {
	sum=sum+arr[i];
}
System.out.println("The sum of array elements is "+sum);
}
}
   