// Switch statement with String
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 09-StringSwitch {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String a=s.nextLine();
		switch(a)
		{
			case "red colour":
			System.out.print("red colour");
			break;
			default:
			System.out.print("no colour");
		}
}
}
