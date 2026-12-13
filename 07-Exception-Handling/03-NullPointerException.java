// Catch a NullPointerException
// Organized from the uploaded Java practice notes.

public class 03-NullPointerException{
	public static void main(String[] args)
	{
		try{
	String str=null;
	System.out.print(str.length());
		}
		catch(NullPointerException e)
		{
			System.out.print("No object");
		}
	}
}
