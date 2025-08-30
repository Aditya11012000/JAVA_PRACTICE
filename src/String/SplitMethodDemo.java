package String;

import java.util.Iterator;

public class SplitMethodDemo {
public static void main(String[] args) {
	String s = "My name, is aditya and , i am doing a software testing , course";
	String s1 =",";
	String[] s2= s.split(s1);
	for (int i = 0; i < s2.length; i++) {
		System.out.println(s2[i]);
	}
}
}
