 package Array;

public class Array_1 {

	public static void main(String[] args) {
		int[] arr = new int[3];
		arr[0]=25;
		 arr[2]=54;
		 arr[1]=300;
		 for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		 int[] arr2 = new int[3];
		 arr2[0]=45;
		 arr2[1]=600;
		 arr2[2]=74;
		 
		 
		 arr=arr2;
		 for (int i = 0; i < arr.length; i++) {
				System.out.println(arr[i]);
			}
		

	}

}
