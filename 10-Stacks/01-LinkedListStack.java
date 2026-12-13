// Stack implementation using linked list
// Organized from the uploaded Java practice notes.

import java.util.*;

public class 01-LinkedListStack{
 static int top=-1;
 static int size;
 static int arr[];

 static void push(int data)
 {
  if(isFull())
  {
	System.out.print("stack is full");
	return;
  }
  else
  {
	top++;
	arr[top]=data;
  }
 }

static boolean isFull()
{
	return top==size-1;
}

static boolean isEmpty()
{
	return top==-1;
}

static void pop()
{
		System.out.println("popped "+ arr[top]);
	top--;

}

static void peek()
{
		System.out.println("peek "+ arr[top]);


}
 static void display()
 {
	for(int i=top;i>=0;i--)
	{
		System.out.print(arr[i]+" ");
	}
 }

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		size=sc.nextInt();
		arr=new int[size];
		for(int i=0;i<size;i++)
		{
			int val=sc.nextInt();
			push(val);
		}
		pop();
		peek();
		display();
	}
}
