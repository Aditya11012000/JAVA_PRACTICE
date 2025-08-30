package Collection_List;

import java.util.LinkedHashSet;

public class HashSet {

	public static void main(String[] args) {
LinkedHashSet lh= new LinkedHashSet();
		
		lh.add(100);
		lh.add("velocity");
		lh.add('A');
		lh.add(null);
		lh.add(100);
		lh.add(null);
		lh.add('B');
		
		System.out.println(lh);
for (int i = 0; i < lh.size(); i++) {
	System.out.println(lh);
}

	}

}
