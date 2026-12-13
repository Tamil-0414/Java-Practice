// HashSet example
// Organized from the uploaded Java practice notes.

// import java.util.HashSet;
import java.util.*;
	public class 02-HashSetExample{
		public static void main(String[] args)
		{
			//ArrayList<Integer> Student=new ArrayList<>();
			HashSet<String> Student=new HashSet<>();
			// Student.add(1);
			// Student.add(12);
			// Student.add(128);
			Student.add("jinu");
			Student.add("jinu");
			Student.add("jinukd");
			Student.add("arun");
       
			for(String i:Student)
			{
				System.out.print(i+" ");
			}
		}
	}
