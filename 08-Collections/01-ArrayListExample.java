// ArrayList example
// Organized from the uploaded Java practice notes.

import java.util.ArrayList;

	public class 01-ArrayListExample{
		public static void main(String[] args)
		{
			//ArrayList<Integer> Student=new ArrayList<>();
			ArrayList<String> Student=new ArrayList<>();
			// Student.add(1);
			// Student.add(12);
			// Student.add(128);
			Student.add("jinu");
			Student.add("jinu");
         for(int i=0;i<Student.size();i++)
		 {
			System.out.print(Student.get(i)+" ");
		 }
			// for(Integer i:Student)
			// {
			// 	System.out.print(i+" ");
			// }
		}
	}
