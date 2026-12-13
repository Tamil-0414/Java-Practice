// Check leap year
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 05-LeapYear {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		if ((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0))
		{
			System.out.println("a is leap year");
		}
		else
		{
			System.out.println("a is not a leap year");
		}
	}
}
