// Doubly linked list practice variant 10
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
public class DoublyLinkedList_10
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
	static void insertatpos(int pos,int ele)
	{
		Node newnode=new Node(ele);
		if(pos==1)
		{
			newnode.next=head;
			head.prev=newnode;
			head=newnode;
			return;
		}
		Node temp=head;
		for(int i=1;i<pos-1;i++)
		{
			temp=temp.next;
		}
		newnode.next=temp.next;
		newnode.prev=temp;
		temp.next.prev=newnode;
		temp.next=newnode;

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
	  int pos=sc.nextInt();
	  int ele=sc.nextInt();
	  //deleteatbegin();
	  //deleteatend();
	  insertatpos(pos,ele);
	  display();
	}
}
