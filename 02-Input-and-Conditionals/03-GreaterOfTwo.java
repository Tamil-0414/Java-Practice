// Compare two numbers using if-else
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 03-GreaterOfTwo {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		if(a>b)
		{
			System.out.println("a is greater");
		}
		else
		{
			System.out.println("b is greater");
		}
	}
}
