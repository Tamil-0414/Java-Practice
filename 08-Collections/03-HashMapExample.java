// HashMap example
// Organized from the uploaded Java practice notes.

import java.util.HashMap;
	public class 03-HashMapExample{
		public static void main(String[] args)
		{
			HashMap<Integer,String> Student=new HashMap<>();
			Student.put(101,"Tamil");
			Student.put(102,"hulk");
			Student.put(103,"Arnold");
			Student.put(101,"");
       
			for(Integer i:Student.keySet())
			{
				System.out.println(i+" "+" "+Student.get(i));
			}
		}
	}

 public String getname()
{
    return name;
}
}
public class Main{
    public static void main(String[] args)
    {
    Scanner sc=new Scanner(System.in);
    String name=sc.nextLine();
    int id=sc.nextInt();
    Student s=new Student(name,id);
   System.out.print(s.getname()+" "+s.getid());
 
    }
}
