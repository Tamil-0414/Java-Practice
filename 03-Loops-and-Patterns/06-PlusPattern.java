// Print a plus pattern
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 06-PlusPattern {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int si=s.nextInt();
		int mid=si/2+1;
		for(int i=1;i<=si;i+=1,System.out.println())
		{
			for(int j=1;j<=si;j+=1)
			{
				if(i==mid|| j==mid)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
		}
}
}
