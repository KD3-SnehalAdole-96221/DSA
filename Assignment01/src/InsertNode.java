

public class InsertNode {
	
	//Assign no 1 Q2
	//In singly linear linked list implement following operations. i. insert a new node after a given data ii.
	//insert a new node before a given data

		
		
		class Node
		{
			private int data;
			private Node next;
			
			Node(int value)
			{
				data=value;
				next=null;
				
			}
		}
		

	public Node head;
	
	public void addLast(int value)
	{
		Node newNode=new Node(value);
		
		if(head==null)
		{
			head=newNode;
			
		}
		else
		{
			Node trav=head;
			while(trav.next!=null)
				trav=trav.next;
			trav.next= newNode;
			
		}
		
		
	}
	
	
	public void insertAfter(int value,int data)
	{
		Node newNode = new Node(value);
		int key=data;
		
		if(head==null)
			return;
		else
		{
			Node trav=head;
			while(trav!=null)
			{
				
				if(trav.data==key)
				{
					newNode.next=trav.next;
					trav.next=newNode;
				}
				trav=trav.next;
			}
		}
			
	}
	
	public void insertBefore(int value,int data)
	{
		
		Node newNode=new Node(value);
		int key=data;
		if(head==null)
			return;
		if (head.data == key) {
	        newNode.next = head;
	        head = newNode;
	        return;
	    }
		
			Node trav=head;
			while(trav!=null)
			{
				if(trav.next!=null && trav.next.data==key ) 
				{
					newNode.next=trav.next;
					trav.next=newNode;
					return;
				}
				trav=trav.next;
			}
			return;
		
		
	}
	public void display()
	{
		Node trav=head;
		while(trav !=null)
		{
			System.out.println("   "+trav.data);
			trav=trav.next;
		}
		System.out.println(" ");
	}
	
	

}
