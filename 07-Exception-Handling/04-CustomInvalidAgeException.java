// Custom checked exception for age validation
// Organized from the uploaded Java practice notes.

class InvalidAgeException extends Exception{
	InvalidAgeException(String message)
	{
		super(message);
	}
}
public class 04-CustomInvalidAgeException{
	
	public static void main(String[] args)
	{
	int age=10;
	try{
	if(age<18)
	{

		throw new InvalidAgeException("not eligible");
	}
		System.out.print("eligible");
	}
	catch(Exception e)
	{
	System.out.print(e.getMessage());
	}
	}
}
