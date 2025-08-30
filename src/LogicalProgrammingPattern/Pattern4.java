package LogicalProgrammingPattern;

public class Pattern4 {

	public static void main(String[] args) {
//		*********
//		  *******
//		   *****
//		    ***
//		      *
		int row = 5;
    	int star = 9;
    	int sp=1;
    	
    	for(int i=1; i<=row; i++){
    	    for(int j=1; j<=sp;j++){
    	        System.out.print(" ");
    	    }
    	    for(int k=1; k<=star;k++){
    	        System.out.print("*");
    	    }
    	    System.out.println();
    	    sp++;
    	    star=star-2;
    	} 
	}

}
