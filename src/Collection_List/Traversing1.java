package Collection_List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Traversing1 {
public static void main(String[] args) {
	
	ArrayList<Object> al= new ArrayList<Object>();
	
	al.add("Pune");
	al.add("Mumbai");
	al.add("Nagpur");
	al.add("Delhi");
	al.add("Pune");
//	for (int i = 0; i <=al.size()-1; i++) {
//		System.out.println(al.get(i));
//	}
	
//	for(String s :al) {
//		System.out.println(s);
//	}	
	al.add("Chennai");
	al.set(4, "Banglore");
	
	Iterator<Object> itr= al.iterator();
	System.out.println(itr.hasNext());
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
	System.out.println("=========================");
	ListIterator<Object> li = al.listIterator();
	while(li.hasNext()) {
		System.out.println(li.next());
	}
	

	
}
}
