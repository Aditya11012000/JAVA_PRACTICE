package Ineritance;

public class A {

	int a=1000;
	
	
	public static void main(String[] args) {
//		System.out.println("kGjGJGJ");
//		A obj= new A();
//		System.out.println(obj.a);

		A obj = new B();
		A o= new A();
		o.Add(6,5);
		System.out.println(o.a);
	}
     
	 public   void Add(int p, int q) {
		 int a=76;
		System.out.println(p+q);
		
		//We can not call by object reference if the object creation done in another method
//System.out.println(o.a); 
	}
}
	