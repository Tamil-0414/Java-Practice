// Singly linked list practice variant 4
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

public class SinglyLinkedList_04
{
static Node head=null;
static void insertatbegin(int data)
{
Node newnode=new Node(data);
if(head==null)
{
	head=newnode;
}
else
{
	newnode.next=head;
	head=newnode;
}
}

static void insertatend(int data)
{
	Node newnode=new Node(data);
	if(head==null)
	{
		head=newnode;
		return;
	}
	Node temp=head;
	while(temp.next!=null)
	{
		temp=temp.next;
	}
	temp.next=newnode;
	newnode=temp;
}


static void deleleatbegin()
{
	head=head.next;
}

static void deleleatend()
{
	Node temp=head;
	while(temp.next.next!=null)
	{
		temp=temp.next;
	}
	temp.next=null;
}
static void middle()
{
	Node slow=head;
	Node fast=head;
	while(fast.next!=null&&fast.next.next!=null)
	{
		slow=slow.next;
		fast=fast.next.next;
	}
	System.out.print(slow.data);
}

static void display()
{
	Node temp=head;
	while(temp!=null)
	{
		System.out.print(temp.data+" ");
	temp=temp.next;
	}
}
	public static void main(String[] args)
	{
       Scanner sc=new Scanner(System.in);
	   int n=sc.nextInt();
	   for(int i=0;i<n;i++)
	   {
		int val=sc.nextInt();
		insertatend(val);
	   }
	   //deleleatbegin();
	   //deleleatend();
	   //display();
	   middle();
	}
}
