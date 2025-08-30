package LogicalProgramms_Array;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class printOnce {
	
public static void main(String[] args) {
	System.out.println("Hi");
	int [] arr= {1,2,2,3,3,3,4,4,4,4};
	
	HashSet<Integer>  hs = new HashSet<Integer>();
	
	for(int i=0;i<arr.length; i++) {
		hs.add(arr[i]);
	}
	
	System.out.println(hs);
	
	Iterator<Integer> it = hs.iterator();
	
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	

}
}
