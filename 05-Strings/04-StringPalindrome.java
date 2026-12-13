// Check whether a string is a palindrome
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 04-StringPalindrome {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String st=s.nextLine();
		String res="";
		for(int i=st.length()-1;i>=0;i-=1)
		{
			res=res+st.charAt(i);
		}
		if(st.equals(res))
		{
			System.out.print("palindrome");
		}
		else
		{
			System.out.print("not a palindrome");
		}
	}
}
