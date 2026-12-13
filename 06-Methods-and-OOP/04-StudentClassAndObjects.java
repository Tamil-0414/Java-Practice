// Student class, objects and fields
// Organized from the uploaded Java practice notes.

import java.util.*; 	
class Student 
{
	String name;
	int id;
	void display()
	{ 
		System.out.print(name+" "+id);
	}
}
public class 04-StudentClassAndObjects
{
	 public static void main(String[] args) 
	 {
		Scanner sc=new Scanner(System.in);
		Student s=new Student(); 
		String name=sc.nextLine(); 
		int id=sc.nextInt(); 
		sc.nextLine();
		s.name=name;
		s.id=id; s.display();
		Student s2=new Student(); 
		name=sc.nextLine();
		id=sc.nextInt();
		s2.name=name; 
		s2.id=id; 
		s2.display();
		} 
}
