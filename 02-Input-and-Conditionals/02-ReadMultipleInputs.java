// Read name, point and ID using Scanner
// Organized from the uploaded Java practice notes.

import java.util.Scanner;
public class 02-ReadMultipleInputs {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("What is your Name");
		String str=s.nextLine();
		System.out.println(str);
		System.out.println("What is your point");
		int point=s.nextInt();
		System.out.println(point);
		s.nextLine();
		System.out.println("What is your id");
		String id=s.nextLine();
		System.out.println(id);
	}
}
