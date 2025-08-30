package String;

public class RepeateSequenceOfString {
public static void main(String[] args) {
	String s1= "bcaeyghebfabcyetybkjgkabc84684abc63767abc 73467 abc";
	int count=1;
	String s2="abc";
	int n = s1.indexOf(s2);    //Store the index of first sequence when found.
 
	System.out.println("Given string is present at index:");
	System.out.println(n);
	//Using loop to check the condition weather s2 present again or not.
	while(s1.contains(s2)) {
		// Storing the index of recently found sequence by adding length of s2 to get the start index of next sequence.
		int nextIndex=s1.indexOf(s2, (n+s2.length())); 
		//If that sequence will not repeated then indexOf method will return -1.
		if(nextIndex==-1) {
			break;
		}
		else {
			System.out.println(nextIndex);
			count++;
		  n=nextIndex; // Set the value of n as nextIndex to find next sequence.
		}
	}
	System.out.println("Given string is present "+count+" times.");
      
      
}
}
