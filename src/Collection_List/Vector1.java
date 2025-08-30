package Collection_List;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class Vector1 {
public static void main(String[] args) {
	Vector<Object > vect = new Vector<Object>();
	System.out.println(vect.capacity());
	vect.add(57);
	vect.add(9.10);
	vect.add(false);
	vect.add('e');
	vect.add("Testing");
	vect.add(900);
	vect.add(700);
	vect.addElement(200);
	vect.add(1, 300);
	vect.addFirst(400);
	vect.addLast("Velocity");
	System.out.println(vect);
	System.out.println(vect.capacity());
	System.out.println("Size "+vect.size());
	System.out.println(vect.get(6));
	System.out.println(vect.getFirst());
	System.out.println(vect.getLast());
	System.out.println(vect.remove(0));
	System.out.println(vect.remove(9.10));
	System.out.println(vect);
//	System.out.println(vect);
//	System.out.println(vect.set(1, 350));
	System.out.println(vect.indexOf("Velocity"));
	System.out.println(vect);
	
	System.out.println("****ForEach Loop");
	for(Object a:vect) 
	{
		System.out.println(a);
	}
	
	System.out.println("\n******* Iterator");
	Iterator<Object> it = vect.iterator();
while(it.hasNext()) {
	System.out.println(it.next());
}
System.out.println("\n*****Enumeration****");

Enumeration<Object> en = vect.elements();
while(en.hasMoreElements()) {
	System.out.println(en.nextElement());
}

	}
}

