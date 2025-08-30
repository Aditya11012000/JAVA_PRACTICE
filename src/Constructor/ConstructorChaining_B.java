package Constructor;

public class ConstructorChaining_B extends ConstructorChaining_A  {
public static void main(String[] args) {
	ConstructorChaining_B o = new ConstructorChaining_B();
//	ConstructorChaining_A o1 = new ConstructorChaining_A();
	}
ConstructorChaining_B(){
	super("Aditya");
	System.out.println("ConstructorChaining_B  class constructor");
}
}
