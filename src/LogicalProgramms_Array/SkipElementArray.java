package LogicalProgramms_Array;

public class SkipElementArray {
public static void main(String[] args) {
	// Input :- int [] arr= {1,2,3,4,5};
	//Output should be
//	2*3*4*5=120
//	1*3*4*5=60
//	1*2*4*5=40
//	1*2*3*5=30
//	1*2*3*4=24
	
	int [] arr1= {1,2,3,4,5};
	printOutput(arr1);
}

public static void printOutput(int [] arr) {
	int product=1;
	for(int i=0; i<arr.length; i++) {
		for(int j=0; j<arr.length; j++) {
			if(j!=i) {
				product=product * arr[j];
			}
		}
		System.out.println(product);
		product=1;
	}
}
}
