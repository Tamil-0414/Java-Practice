// Implementing multiple interfaces
// Organized from the uploaded Java practice notes.

import java.util.*;
interface Academic{
	void marks();
}
interface Percentage{
	void Attendance();
}
class Student implements Academic,Percentage
{
	private int[] mark;
	private int percentage;
	Student(int[] mark,int percentage)
	{
		this.mark=mark;
		this.percentage=percentage;
	}
	public void marks()
	{
		for(int m:mark)
		{
        System.out.println("mark"+ m);
		}
		
      
	}
	public void Attendance()
	{
      System.out.println("percentage"+" "+percentage);
	}
}
public class 12-MultipleInterfaces{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
int[] mark=new int[n];
for(int i=0;i<n;i++)
{
	mark[i]=sc.nextInt();
}
		int percentage=sc.nextInt();
		Student obj=new Student(mark,percentage);
		obj.marks();
		obj.Attendance();
	}
}
