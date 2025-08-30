package Collection_List;

import java.util.ArrayList;

public class ArrayListPract {
	
public static void main(String[] args) {
	ArrayList<Integer> arr= new ArrayList<Integer>();
	arr.add(7474);
	arr.add(674);
	arr.add(7346);
//	arr.add('g');
//	arr.add(5.8);
//	arr.addFirst(false);
	arr.addLast(5000);
//	arr.add(arr);
//	arr.add(arr);
	System.out.println(arr); 
	//arr.clear();
//		System.out.println(arr);
//	arr.addFirst("Software");
//	arr.addLast("Testing");
//	
//	System.out.println(arr); 
//
//System.out.println(arr.get(4));
//	System.out.println(arr);
//	System.out.println(arr.getFirst());
//
//	System.out.println(arr.getLast());
//	
//	// REMOVE METHOD
//	
//	System.out.println(arr);
//
// arr.remove(true);
//	System.out.println(arr);
//	
//	System.out.println(arr.indexOf("Aditya"));
//	System.out.println(arr.lastIndexOf(false));
	Object arr1 = arr.clone();
	System.out.println(arr1);
;	
}
}

//In case of integer Remove method can be accessible  by index number only.
//But in case of float and double values we can access it by both index as well as value also.
//We can add complete arraylist in another arraylist, so that it will consider that added arraylist as one element only.
//we can get that arraylist by its index number.


