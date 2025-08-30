package LogicalProgramms_Array;

public class ArrangeEvenOddNumbers {
public static void main(String[] args) {
	 
	int [] arr = {3,4,9,35,67,56,43,89,90,65,78};
	int []newArr= {};
	for(int i=0; i<arr.length;i++) {
		if(arr[i]%2!=0) {
			newArr[i]=arr[i];
		}
		else {
			newArr[newArr.length]=arr[i];
		}
	}
	
	for(int n:newArr) {
		System.out.println(n);
	}
}
}
