package LogicalProgrammingPattern;

public class Pattern2 {

	public static void main(String[] args) {
//		             *
//		           **
//		         ***
//		       ****
//		     *****
//		   ******  

		
		 int row=6;	
		 int star=1;
		 int sp=5;
		 
		 for (int i = 1; i <=row; i++) {
			for(int j=1;j<=sp; j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=star; k++) {
				System.out.print("*");
			}
			System.out.println();
			star++;
			sp--; 
		}
	}

}
