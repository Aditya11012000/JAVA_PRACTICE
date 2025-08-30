 package Constructor;

public class A {

	public static void main(String[] args) {
  
	A o= new A();
	//	A o1 = new A(6);
	}
	
	    A(){
		System.out.println("This is the class A non-parameterized constructor");
	}
	  
	 A(int a){
		System.out.println("This is the parameterized constructor with integer "+ a);
	}

}

// CAN CONSTRUCTOR BE A STATIC ?
// :-----  Constructor gets invoke when we create an object, and static members does not belongs to objects or instances. So constructor never be  static.


 
//   Public : We can use that constructor from any class in any package.
//
//   Private :-  We can use this constructor within the same class only.
//                     Means we can create the object of that class in a same class only. It will not allow any other class to create 
//                     the object as well as it will prevent inheritance from any other class.
//                     
//   Protected :-  We can use this constructor within the package only. We can not use it from outside package.
//                            But, it wi allow inheritance.
//                            
//     Default  :-  We can use this constructor within the package only.                      
