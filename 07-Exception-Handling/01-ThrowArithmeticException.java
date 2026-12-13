// Throw and catch an ArithmeticException
// Organized from the uploaded Java practice notes.

public class 01-ThrowArithmeticException {
	public static void main(String[] args) {
		int age=18;
		try
		{
		if(age<18)
		{
			throw new ArithmeticException("not eligible");
		}
		System.out.println("Eligible");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
}
