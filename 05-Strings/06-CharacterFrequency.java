// Count character frequency
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 06-CharacterFrequency {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String st=s.nextLine();
		st=st.toLowerCase();
		int[] freq=new int[256];
		for(int i=0;i<st.length();i+=1)
		{
			char ch=st.charAt(i);
			freq[ch]+=1;
		}
		for(int i=0;i<256;i+=1)
		{
			if(freq[i]>0)
			System.out.println((char)i+"="+freq[i]);
		}
	}
}
