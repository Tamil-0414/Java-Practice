// Nested if comparison example
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 07-NestedIfComparison {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		if (a!=b)
		{
			System.out.println("both are not equal");
		if (a<b)
		{
			System.out.println("b is greater");
		if (a>b)
		{
			System.out.println("a is greater");
		}
		}

		else
		{
			System.out.println("both are equal");
		}
	}
}
}
