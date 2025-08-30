package LogicalProgrammingPattern;

public class Pattern6 {

	public static void main(String[] args) {
//		*****
//		  ****
//		    ***
//	    	  **
//	 	        *
//		      **
//		    ***
//		  ****
//		*****
	
		int row =9;
	       int star=5;
	       int sp = 0;
	       for(int i=1;i<=row;i++){
	           for(int j=1; j<=sp; j++){
	               System.out.print(" ");
	           }
	           for(int k=1; k<=star; k++){
	               System.out.print("*");
	           }
	           System.out.println();
	           if(i<5){
	               sp++;
	               star--;
	           }
	            else{
	                sp--;
	                star++;
	            }
	       }
		

	}

}
