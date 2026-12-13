// Print a string in reverse
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 03-ReverseString {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String st=s.nextLine();
		int count=0;
		for(int i=st.length()-1;i>=0;i-=1)
		{
			System.out.print(st.charAt(i));
		}
	}
}
