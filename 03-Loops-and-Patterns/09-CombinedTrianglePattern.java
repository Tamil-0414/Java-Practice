// Print combined increasing and decreasing triangles
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 09-CombinedTrianglePattern {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int si=s.nextInt();
		for(int i=0;i<=si;i+=1,System.out.println())
		{
			for(int j=1;j<=i;j+=1)
			{
					System.out.print("8 ");
			}
		}
		for(int i=si;i>=1;i-=1,System.out.println())
		{
			for(int j=1;j<=i;j+=1)
			{
					System.out.print("8 ");
			}
		}
}
}
