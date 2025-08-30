package Collection_List;

import java.util.HashMap;

public class HashMapStudy {
public static void main(String[] args) {
	HashMap<Integer, String> hm= new HashMap<Integer, String>();
	System.out.println(hm);
	//If all  keys are from integer 0 to 9 then it maintain the order of insertion in ascending order.
	//For all other values it is random insertion.
	hm.put(11, "Mumbai");
	hm.put(13, "Pune");
	hm.put(null, "Delhi");
	hm.put(null, "Nagpur");
	hm.put(12, "Bangalore");
	hm.put(10, "Chennai");
	System.out.println(hm);
	
	//Order of insertion is random
	HashMap<Character, String> hm1=new HashMap<Character, String>();
	hm1.put('a',"Mumbai");
	hm1.put('g',"Pune");
	hm1.put('z',"Delhi");
	hm1.put('t',"Nagpur");
	hm1.put('y',"Bangalore");
	hm1.put('e',"Hyderabad");
	hm1.put('n',"Chennai");
	System.out.println(hm1);
	System.out.println(hm.get(19));
	
	System.out.println(hm1.isEmpty());
	

}
}
