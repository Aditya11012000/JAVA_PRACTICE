package Array;

public class MultidiamentionalArray {

	public static void main(String[] args) {
//		int[][] arr = new int [5][5];
		
		int [][] arr = {{3,4,5,6,7},{5,4,2,3,4},{4,9,5,6,7},{5,4,5,6,7},{10,20,15,30,50}};
		
//		arr[0][0]=6786;
//		arr[0][1]=545;
//		arr[0][2]=212;
//		arr[0][3]=989;
		
		for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr.length; j++) {
			System.out.println(arr[i][j]);
		}	
		}

	}

}
