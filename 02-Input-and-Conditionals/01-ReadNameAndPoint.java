// Read a name and integer using Scanner
// Organized from the uploaded Java practice notes.

import java.util.Scanner;
public class 01-ReadNameAndPoint {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("What is your Name");
		String str=s.nextLine();
		System.out.println(str);
		System.out.println("What is your point");
		int point=s.nextInt();
		System.out.println(point);
	}
}
