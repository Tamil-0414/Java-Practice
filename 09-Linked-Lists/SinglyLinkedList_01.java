// Singly linked list practice variant 1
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
public class SinglyLinkedList_01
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
	static void display()
	{
		Node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		for(int i=0;i<a;i++)
		{
			int val=s.nextInt();
			insertatbegin(val);
			display();
		}
	}
}
