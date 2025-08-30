package String;

public  class StringMethods {

	
  static void main(String[] args) {
        //Equals_Method("Velocity", "Pune");
      //  Contains_Method("sgsgfgegheiheih");78
	 //IndexOfMethod();
	  String s= "t means THAT if we WILl ChaNGE the vaLuE For that referNCE varIAble, THEn it WILL NOt afFeCt tHe ExISTINGmemory locatIOn IT ill creAte NEw OBJEct AND ALLOCate new meMory to that valUE";
	  s.toLowerCase();
	  System.out.println(s);
	  System.out.println("Hello");
	  	  }
 
//equals Method
 public  void Equals_Method(String s1, String s2) {
	  System.out.println("===================================");
	 System.out.println(s1.equals(s2));	 
}
  
 //Contains method
 public  void Contains_Method(String s) {
	 String str = "My name is aditya" ;
System.out.println(str.length());
	 System.out.println(str.contains(""));
//	System.out.println(str.isEmpty());
//	 System.out.println(str.isBlank());
//	 
//	 System.out.println(str.charAt(17 ));
	 
}
 
 // IndexOf Method 
 public  void  IndexOfMethod() {
	 String str = "Velocity institute  etfrrfetde of pune";
	 System.out.println("Length = "+str.length());
	 System.out.println("============================");
	  System.out.println(str.indexOf("etd"));
	  System.out.println(str.lastIndexOf('e'));
 }
	
}

//In Java, String is immutable, which means that once a String object is created, 
//its value cannot be changed.
//It means THAT if we WILl ChaNGE the vaLuE For that referNCE varIAble, THEn it WILL NOt afFeCt tHe 
//ExISTINGmemory locatIOn IT ill creAte NEw OBJEct AND ALLOCate new meMory to that valUE

 


