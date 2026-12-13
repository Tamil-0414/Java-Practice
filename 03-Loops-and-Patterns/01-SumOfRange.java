// Sum integers between a start and end value
// Organized from the uploaded Java practice notes.

import java.util.*;
 public class 01-SumOfRange {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int start=s.nextInt();
		int end=s.nextInt();
		int sum=0;
		while(start<=end)
		{
			sum=sum+start;
			start++;
		}
		System.out.print(sum);
}
}
