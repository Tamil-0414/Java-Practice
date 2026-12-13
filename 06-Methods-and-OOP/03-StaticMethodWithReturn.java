// Static method returning a sum
// Organized from the uploaded Java practice notes.

import java.util.*;
public class 03-StaticMethodWithReturn {
	static int add(int a,int b)
	{
		int sum=a+b;
		return sum;
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		System.out.print(add(a,b));
	}
}
