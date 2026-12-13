// Validate balanced parentheses
// Organized from the uploaded Java practice notes.

import java.util.*;

public class 03-ValidParentheses{
	public static int precedance(char ch)
	{
		if(ch=='*'||ch=='/') return 2;
		if(ch=='+'||ch=='-') return 1;

		return 0;
	}
	public static void main(String[] args)
	{
     Scanner sc=new Scanner(System.in);
	 String str=sc.next();

	 Stack<Character> Operator= new Stack<>();
	 Stack<String> Operand = new Stack<>();

	 for(int i=0;i<str.length();i++)
	 {
		char ch=str.charAt(i);
		if(ch=='(')
		{
			Operator.push(ch);
		}
		else if(ch==')')
		{
			while(!Operator.isEmpty() && Operator.peek()!='(')
			{
				char opr=Operator.pop();
				String value2=Operand.pop();
				String value1=Operand.pop();
				Operand.push(opr + value1 + value2);
			}
			Operator.pop();
		}	
		else if(ch=='+'||ch=='-'||ch=='*'||ch=='/')
		{
			while(!Operator.isEmpty() && Operator.peek()!='(' && precedance(ch)<=precedance(Operator.peek()))
			{
                char opr=Operator.pop();
				String value2=Operand.pop();
				String value1=Operand.pop();
				Operand.push(opr + value1 + value2);
			}
			Operator.push(ch);
		}
		else{
			Operand.push(""+ch);
		}
	 }
	 while(!Operator.isEmpty())
	 {
		char opr=Operator.pop();
				String value2=Operand.pop();
				String value1=Operand.pop();
				Operand.push(opr + value1 + value2);
	 }
	 System.out.print(Operand.peek());
	}
}
