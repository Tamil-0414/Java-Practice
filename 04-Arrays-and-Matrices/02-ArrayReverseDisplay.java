// Display array elements in reverse order
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 02-ArrayReverseDisplay {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int[] arr=new int[a];
		for(int i=0;i<a;i+=1)
		{
			arr[i]=s.nextInt();
		}
		for(int i=a-1;i>=0;i-=1)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
