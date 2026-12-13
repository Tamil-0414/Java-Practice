// Print a solid square pattern
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 03-SolidSquarePattern {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int si=s.nextInt();
		for(int i=0;i<si;i+=1,System.out.println())
		{
			for(int j=0;j<si;j+=1)
			{
				System.out.print("!");
			}
		}
}
}
