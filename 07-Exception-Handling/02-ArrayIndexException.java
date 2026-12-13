// Catch an array index exception
// Organized from the uploaded Java practice notes.

public class 02-ArrayIndexException {
	public static void main(String[] args) {
		try
		{
			int[] arr={14,24,51};
			System.out.print(arr[4]);
		}
		catch(Exception e)
		{
			System.out.println("array out of bound");
		}
	}
}
