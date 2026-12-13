// Calculate factorial using a for loop
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 02-Factorial {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int end=s.nextInt();
		int fact=1;
		for(int i=end;i>=1;i-=1)
		{
			fact=fact*i;
		}
		System.out.print(fact);
}
}
