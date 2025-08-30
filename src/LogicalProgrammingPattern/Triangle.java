package LogicalProgrammingPattern;

public class Triangle {
 public static void main(String[] args) {
	 int star = 1;
	 int row= 5;
	 int sp = 4;
	 
	 for(int i=1; i<=row; i++) {
		 for(int j=1; j<=sp; j++) {
			 System.out.print(" ");
		 }
		 for(int k=1; k<=star; k++) {
			 System.out.print("*");
		 }
		 System.out.println();
		 sp-=1;
		 star+=2;
	 }
}
}
