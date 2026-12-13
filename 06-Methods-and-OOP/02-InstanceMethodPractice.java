// Repeated instance method practice
// Organized from the uploaded Java practice notes.

public class 02-InstanceMethodPractice {
	void add(int a,int b)
	{
		int sum=a+b;
		System.out.print(sum);
	}
	public static void main(String[] args) {
		Main obj=new Main();
		int a=4,b=4;
		obj.add(a,b);
	}
}
