// Private fields with getters and setters
// Organized from the uploaded Java practice notes.

class Methodoverloading
{
	void add(int a)
	{
		System.out.println(a+9);
	}
	void add(int a,int b)
	{
		System.out.println(a+b);
	}
}
	public class 06-Encapsulation{
		public static void main(String[] args){
			Methodoverloading obj=new Methodoverloading();
			obj.add(9);
			obj.add(9,10);
		}
	
}
