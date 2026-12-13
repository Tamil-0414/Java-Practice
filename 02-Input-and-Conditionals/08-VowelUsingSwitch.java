// Check vowel using switch
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 08-VowelUsingSwitch {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		char a=s.next().charAt(0);
		switch(a)
		{
			case 'A':
			case 'a':
			case 'E':
			case 'e':
			case 'I':
			case 'i':
			case 'O':
			case 'o':
			case 'U':
			case 'u':
			System.out.print("vowel");
			break;
			default:
			System.out.print("not a vowel");
		}
}
}
