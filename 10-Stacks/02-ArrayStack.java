// Stack implementation using array
// Organized from the uploaded Java practice notes.

import java.util.*;

public class 02-ArrayStack{
 static int top=-1;
 static char stack[];

 static void push(char c)
 {
	top++;
	stack[top]=c;
 }

static char pop()
{
	return stack[top--];
}

public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		stack=new char[str.length()];
        boolean valid=true;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch=='{'||ch=='('||ch=='[')
			{
				push(ch);
			}
			else
			{
				if(top==-1)
				{
		valid=false;
		break;
				}
				char p=pop();
				if((ch==')' && p!='(')||(ch=='}' && p!='{')||(ch==']' && p!='['))
				{
				valid=false;
				break;
			}
		}
	}
	if(top!=-1)
		valid=false;
	
	if(valid)
      System.out.print("valid");
	else
System.out.print("not valid");
	
}
}
