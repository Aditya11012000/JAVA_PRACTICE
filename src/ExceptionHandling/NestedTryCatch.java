package ExceptionHandling;

public class NestedTryCatch {
public static void main(String[] args) {

	String s= "Software Testing";
	
	try {
		//Nested try catch block
		try {
			System.out.println(100/0);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}	
		System.out.println(s.charAt(20)); 
	}
	catch(StringIndexOutOfBoundsException e){
//		System.out.println(e.getStackTrace());
		System.out.println(e.getMessage());
	}
	catch (Exception e) {
    System.out.println(e.getMessage());
	}
}
}
