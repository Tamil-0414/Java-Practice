// Doubly linked list practice variant 9
// Organized from the uploaded Java practice notes.

import java.util.*;

class Node
{
int data;
Node next;
Node prev;
Node(int data)
{
	this.data=data;
	next=prev=null;
}
}
public class DoublyLinkedList_09
{
	static Node head=null;
	static Node tail=null;

	static void insertatend(int data)
	{
		Node newnode=new Node(data);
     if(head==null)
	 {
		head=tail=newnode;
		return;
	 }
	
		tail.next=newnode;
		newnode.prev=tail;
		tail=newnode;
	 
	}
	static void insertatbegin(int data)
	{
		Node newnode=new Node(data);
		if(head==null)
		{
			head=tail=newnode;
			return;
		}
		newnode.next=head;
		head.prev=newnode;
		head=newnode;
	}
	static void deleteatend()
	{
		tail=tail.prev;
		tail.next=null;
	}
	static void deleteatbegin()
	{
		head=head.next;
		head.prev=null;
	}

    static void display()
	{
		Node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}

		// Node temp=tail;
		// while(temp!=null)
		// {
		// 	System.out.print(temp.data+" ");
		// 	temp=temp.prev;
		// }
	}

	public static void main(String[] args)
	{
      Scanner sc=new Scanner(System.in);
	  int n=sc.nextInt();
	  for(int i=0;i<n;i++)
	  {
		int val=sc.nextInt();
		insertatend(val);
		//insertatbegin(val);
	  }
	  deleteatbegin();
	  deleteatend();
	  display();
	}
}
