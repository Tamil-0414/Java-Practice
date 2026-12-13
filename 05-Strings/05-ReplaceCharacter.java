// Replace a selected character
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 05-ReplaceCharacter {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String st=s.nextLine();
		char find=s.next().charAt(0);
		char replace=s.next().charAt(0);
		String res="";
		for(int i=0;i<st.length();i+=1)
		{
			char ch=st.charAt(i);
			if(ch==find)
			{
				res=res+replace;
			}
			else
			{
				res+=ch;
			}
		}
		System.out.print(res);
	}
}
