package String;

public class RepeatCharacters {
public static void main(String[] args) {
	String s= "	engineering";
	int count =0;
	for (int i =0 ; i < s.length(); i++)
	{
		
		for(int j=i+1;j<s.length(); j++) 
		{
			if(s.charAt(i)==s.charAt(j)) 
			{
				count++;
		   }
	}
	if(count >0) {
	System.out.println(s.charAt(i));
		}
		count=0;
	}
}
}
