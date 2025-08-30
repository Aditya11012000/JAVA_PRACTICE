package LogicalProgramms_Array;

public class CountRepitativeElements {

	public static void main(String[] args) {
		
		int [] arr= {3,4,5,4,3,5,5,3,3,4,3,3,2,7,8,9,6,4,3};
		int count=0;
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]==arr[j]) {
					count++;
				}		
			}
			if(count>0) {
				System.out.println(arr[i]+" is repeatative "+count+" times");
				count=0;
			}
		}

	}

}
