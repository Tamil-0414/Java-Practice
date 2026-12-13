// Find maximum value in each matrix row
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 10-MaximumInEachRow {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int row=s.nextInt();
		int col=s.nextInt();
		int[][] arr=new int[row][col];
		for(int i=0;i<row;i+=1)
		{
			for(int j=0;j<col;j+=1)
			{
				arr[i][j]=s.nextInt();
			}
		}
		for(int i=0;i<row;i+=1,System.out.println())
		{
			int max=arr[i][0];
			for(int j=0;j<col;j+=1)
			{
				if(arr[i][j]>max)
				{
					max=arr[i][j];
				}
			}
				System.out.print(max+" ");
		}
	}
}
