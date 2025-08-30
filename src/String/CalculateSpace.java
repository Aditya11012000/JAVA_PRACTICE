package String;

import InterfacePractice.Main;

public class CalculateSpace {
public static void main(String[] args) {
	String s= "f sdf sf sds fs fsfs sa fs f ";
	int count =0;  
	for(int i=0; i<=s.length()-1; i++) {
		if(s.charAt(i) == ' ') {
			count++;
		}
	}
	System.out.println(count);
}
}
