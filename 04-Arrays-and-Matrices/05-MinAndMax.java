// Find minimum and maximum array values
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 05-MinAndMax {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int[] arr=new int[a];
		for(int i=0;i<a;i+=1)
		{
			arr[i]=s.nextInt();
		}
		int min=arr[0];
		for(int i=0;i<a;i+=1)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println(min);
		int max=arr[0];
		for(int i=0;i<a;i+=1)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.print(max);
	}
}
