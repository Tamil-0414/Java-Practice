// Singly linked list practice variant 5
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

public class SinglyLinkedList_05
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
static void insertatpos(int pos,int ele)
{
	Node newnode=new Node(ele);
	Node temp=head;
	if(pos==1)
	{
		insertatbegin(ele);
		return;
	}
	for(int i=1;i<pos;i++)
	{
		temp=temp.next;
	}
	newnode.next=temp.next;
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
	   int pos=sc.nextInt();
	   int ele=sc.nextInt();
	   //deleleatbegin();
	   //deleleatend();
	   //middle();
	   insertatpos(pos,ele);
	   display();

	}
}
