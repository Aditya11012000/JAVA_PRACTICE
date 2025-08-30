package ExceptionHandling;

public class Test1 {

	public static void main(String[] args) {
		String s= null;
		int a=10;
		String s1= "Aditya";
//		System.out.println(s.length());
//		System.out.println(a/0);
//		System.out.println(s1.charAt(7));
		
		try {
			System.out.println(s.length());
		       } 
		catch (NullPointerException e) {
			System.out.println("Can't getting length for null value");
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println(s1.charAt(7));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			}
		
	}
}
