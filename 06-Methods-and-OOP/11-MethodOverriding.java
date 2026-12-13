// Method overriding and runtime polymorphism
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
	private int mark; 
	private int percentage; 
	Student(int mark,int percentage) 
	{ 
	    this.mark=mark; 
	    this.percentage=percentage; 
	} public void marks() { 
		System.out.println("mark"+ mark);
		 } 
public void Attendance() 
	{ 
		System.out.println("percentage"+" "+percentage); 
		}
		 }
public class 11-MethodOverriding{ public static void main(String[] args) { 
	Scanner sc=new Scanner(System.in); 
	int mark=sc.nextInt(); 
	int percentage=sc.nextInt(); 
	Student obj=new Student(mark,percentage); 
	obj.marks(); 
	obj.Attendance(); 
	} 
	}
