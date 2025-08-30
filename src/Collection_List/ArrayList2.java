package Collection_List;

import java.util.ArrayList;

public class ArrayList2 {
	
public static void main(String[] args) {
	
  ArrayList<Object> al = new ArrayList<Object>();
al.add(100);
al.add("Software");
al.add(true);
al.add(false);
al.add(6.8);
al.add(null);
System.out.println(al);

al.addFirst(200);
al.addLast("Testing");
System.out.println(al);

//al.clear(); // To clear all elements of the list
//System.out.println(al);

System.out.println(al.getFirst()); // Return First element of list.
System.out.println(al.getLast()); //Return Last element of list.
System.out.println(al.get(6)); // Return a element of list from a particular index.

al.remove(1);  // Remove element by index number
al.remove("Software"); // Remove element by value
System.out.println(al);
al.removeFirst();
System.out.println(al);

System.out.println(al.size());

al.addLast(200); // Adding the element at last.
System.out.println(al);

System.out.println(al.indexOf(200));// Return the index of particular value.
System.out.println(al.lastIndexOf(200)); // Return last index of particular value.
System.out.println(al);

al.add(4, 700);  // Inserting the value at a particular index
System.out.println(al);
}
}
