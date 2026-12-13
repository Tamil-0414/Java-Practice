// Circular linked list practice variant 12
// Organized from the uploaded Java practice notes.

import java.util.*;

class Node
{
int data;
Node next;
Node(int data)
{
	this.data=data;
	next=null;
}
}
public class CircularLinkedList_12
{
	static Node head=null;
    static Node tail=null;
 
   static void insertatbegin(int data)
   {
	Node newnode=new Node(data);
	if(head==null)
	{
		head=tail=newnode;
        tail.next=head;
		return;
	}
	newnode.next=head;
	head=newnode;
	 tail.next=head;
   }

     static void insertatend(int data)
   {
	Node newnode=new Node(data);
	if(head==null)
	{
		head=tail=newnode;
        tail.next=head;
		return;
	}
	tail.next=newnode;
	tail=newnode;
	tail.next=head;

   }

    static void display()
	{
		Node temp=head;
		do
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		while(temp!=head);
		
	}

	public static void main(String[] args)
	{
      Scanner sc=new Scanner(System.in);
	  int n=sc.nextInt();
	  for(int i=0;i<n;i++)
	  {
		int val=sc.nextInt();
		//insertatbegin(val);
		insertatend(val);
	}
	display();
	}
}
