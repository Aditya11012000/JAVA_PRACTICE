package Collection_List;

import java.util.ArrayList;

public class ArrayList3 {
public static void main(String[] args) {
	
	ArrayList<String> al= new ArrayList<String>();
	
al.add("Pune");
al.add("Mumbai");
al.add("Nagpur");
al.add("Delhi");
al.add("Pune");

 Object al1= al.clone();
 
System.out.println(al);
System.out.println(al1);
System.out.println(al.isEmpty());
System.out.println(al.contains("Akola"));

//Replace the existing element at given index
System.out.println(al.set(0, "Akola")); 
System.out.println(al);
}
}
