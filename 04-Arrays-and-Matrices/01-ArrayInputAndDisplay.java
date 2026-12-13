// Read and display array elements
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 01-ArrayInputAndDisplay {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int[] arr=new int[a];
		for(int i=0;i<a;i+=1)
		{
			arr[i]=s.nextInt();
		}
		for(int i=0;i<a;i+=1)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
