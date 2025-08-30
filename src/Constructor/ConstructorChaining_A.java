package Constructor;

public class ConstructorChaining_A {
public static void main(String[] args) {
	ConstructorChaining_A O = new ConstructorChaining_A();
    	
}

 ConstructorChaining_A() {
												
	 this(100);
	System.out.println("Constructor of ConstructorChaining_A");
}

 ConstructorChaining_A(int a){
	 
	 this("Testing");
	 System.out.println("Parameterised constructor of ConstructorChaining_A with int "+a);
 }
 
 ConstructorChaining_A(String a){
	 
	 System.out.println("Parameterised constructor of ConstructorChaining_A with string "+a);
 }
}
