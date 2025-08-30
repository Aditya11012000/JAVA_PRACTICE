package Collection_List;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class LinkedHashMapStudy {
public static void main(String[] args) {
	//Order of insertion is maintain.
	LinkedHashMap<Character, String> lh = new LinkedHashMap<Character, String>();
	lh.put('a',"Mumbai");
	lh.put('g',"Pune");
	lh.put('z',"Delhi");
	lh.put('t',"Nagpur");
	lh.put('y',"Bangalore");
	lh.put('e',"Hyderabad");
	lh.put('n',"Chennai");
	System.out.println(lh);
	System.out.println(lh.size());
	
	//Order of insertion is maintain.
//	LinkedHashMap<Integer, String> lh1= new LinkedHashMap<Integer, String>();
	TreeMap<String, Integer> lh1= new TreeMap<String, Integer>();

	lh1.put( "Nagpur", 2);
	lh1.put("Mumbai", 3);
	lh1.put( "Delhi",4);
	lh1.put("Pune",1);
	lh1.put( "Chennai", 5);
	System.out.println(lh1);
}
}
