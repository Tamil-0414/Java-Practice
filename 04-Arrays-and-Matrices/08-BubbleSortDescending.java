// Bubble sort in descending order
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 08-BubbleSortDescending {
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
			for(int j=0;j<a-1;j+=1)
			{
				if (arr[j]<arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int i=0;i<a;i+=1)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
