// Interface implementation with array data
// Organized from the uploaded Java practice notes.

import java.util.*;
interface Academic{
	void marks();
	void sum();
}
interface Percentage{
	void Attendance();
}
class Student implements Academic,Percentage
{
	private int[] mark;
	private int percentage;
	private int sum;
	Student(int[] mark,int percentage,int sum)
	{
		this.mark=mark;
		this.percentage=percentage;
		this.sum=sum;
	}
	public void marks()
	{
		for(int m:mark)
		{
        System.out.println("mark"+ m);
		}
	}
	public void sum()
	{
        System.out.println("sum"+ sum);
	}
	public void Attendance()
	{
      System.out.println("percentage"+" "+percentage);
	}
}
public class 13-InterfaceWithArray{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
int[] mark=new int[n];
for(int i=0;i<n;i++)
{
	mark[i]=sc.nextInt();
}
int sum=0;
for(int i=0;i<mark.length;i+=1)
{
	sum=sum+mark[i];
}
		int percentage=sc.nextInt();
		Student obj=new Student(mark,percentage,sum);
		obj.marks();
		obj.sum();
		obj.Attendance();
	}
}
