package Encapsulation;

public class Test2  {
	
public static void main(String[] args) {
	
	Test1 t = new Test1();
	
   System.out.println(t.getName());
   System.out.println(t.getNum());
   
   t.setName("Velocity");
   
   System.out.println(t.getName());
}
}
