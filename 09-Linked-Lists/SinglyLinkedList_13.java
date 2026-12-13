// Singly linked list practice variant 13
// Organized from the uploaded Java practice notes.

import java.util.*;
class Node
{
	int data;
	Node next;
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}

}
public class SinglyLinkedList_13{
static Node top=null;
static void push(int data)
{
	Node newnode=new Node(data);
	if(top==null)
	{
		top=newnode;
		return;
	}
	newnode.next=top;
	top=newnode;
}
static void pop()
{
	System.out.println("popped"+top.data);
	top=top.next;
}
static void peek()
{
	System.out.print("peek"+top.data);
}
static void display()
{
	Node temp=top;
    while(temp!=null){
		System.out.print(temp.data+" ");
		temp=temp.next;
	}
}	
	public static void main(String[]args){
		Scanner s=new Scanner(System.in);
        int a=s.nextInt();
		for(int i=0;i<a;i++)
		{
			int val=s.nextInt();
			push(val);
		}
		// pop();
		// peek();
		display();
	}
}
