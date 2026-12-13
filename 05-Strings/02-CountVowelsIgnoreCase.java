// Count vowels after converting to lowercase
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 02-CountVowelsIgnoreCase {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String st=s.nextLine();
		int count=0;
		for(int i=0;i<st.length();i+=1)
		{
			char c=Character.toLowerCase(st.charAt(i));
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count+=1;
			}
		}
		System.out.print(count);
	}
}
