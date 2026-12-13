// Check whether a number is even or odd
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 04-EvenOrOdd {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		if(a%2==0)
		{
			System.out.println("a is even");
		}
		else
		{
			System.out.println("a is odd");
		}
	}
}
