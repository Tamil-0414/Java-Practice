// Print square with both diagonals
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 05-DiagonalSquarePattern {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int si=s.nextInt();
		for(int i=1;i<=si;i+=1,System.out.println())
		{
			for(int j=1;j<=si;j+=1)
			{
				if(i==1 || j==1 || i==si || j==si||i==j||i+j==si+1)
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
