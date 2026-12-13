// Student constructor example
// Organized from the uploaded Java practice notes.

import java.util.*;

class Student 
{
    String name;
    int id;

    Student(String n, int val)
    {
        name = n;
        id = val;
    }

    void display()
    { 
        System.out.println(name + " " + id);
    }
}

public class 05-StudentConstructor
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int id = sc.nextInt();

        Student s = new Student(name, id);

        s.display();
    } 
}
