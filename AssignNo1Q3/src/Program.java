
public class Program {
	class Node {
		private int data;
		
		private Node next;

		Node(int data) {
			this.data = data;
			next = null;
		}

	}

	Node head;

	Program() {
		head = null;
	}


	public void insertSorted(int newData) {
		Node newNode = new Node(newData);
		if (head == null || head.data >= newData) {
			newNode.next = head;
			head = newNode;
			return;
		}
		Node current = head;
		while (current.next != null && current.next.data < newData) {
			current = current.next;
		}
		newNode.next = current.next;
		current.next = newNode;
	}

	public void display() { 
		Node current = head;
		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
	}
	
	
	
	public static void main(String[] args) {
		Program list=new Program();
		list.insertSorted(20);
		list.insertSorted(30);
		list.insertSorted(40);
		list.insertSorted(10);
		list.display();
	}
	
	
	
	
	
	
}


