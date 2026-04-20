
public class SinglyLinkedList {
	
	
	    // Node structure
	    static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	            this.next = null;
	        }
	    }

	    private Node head;
	    private Node tail;
	    private int size;

	    public SinglyLinkedList() {
	        this.head = null;
	        this.tail = null;
	        this.size = 0;
	    }
	    
	    public void addFirst(int val) {
	        Node newNode = new Node(val);
	        if (head == null) {
	            head = tail = newNode;
	        } else {
	            newNode.next = head;
	            head = newNode;
	        }
	        size++;
	    }
	    
	    public void addLast(int val) {
	        Node newNode = new Node(val);
	        if (tail == null) {
	            head = tail = newNode;
	        } else {
	            tail.next = newNode;
	            tail = newNode;
	        }
	        size++;
	    }
	    
	    public void deleteFirst() {
	        if (head == null) {
	            System.out.println("List is empty.");
	            return;
	        }
	        
	        // Move head to the next node
	        head = head.next;
	        
	        // If list is now empty, update tail too
	        if (head == null) {
	            tail = null;
	        }
	        size--;
	    }
	    
	    public void deleteLast() {
	        if (head == null) return;

	        if (head == tail) {
	            // Only one node in the list
	            head = tail = null;
	        } else {
	            // Start from head to find the second-to-last node
	            Node current = head;
	            while (current.next != tail) {
	                current = current.next;
	            }
	            
	            // Break the link to the last node
	            current.next = null;
	            // Move the tail pointer back
	            tail = current;
	        }
	        size--;
	    }
	    
	    public void addAtPosition(int val, int pos) {
	        if (pos < 0 || pos > size) return; // Basic validation
	        
	        if (pos == 0) {
	            addFirst(val);
	            return;
	        }
	        if (pos == size) {
	            addLast(val);
	            return;
	        }

	        Node newNode = new Node(val);
	        Node prev = head;
	        for (int i = 0; i < pos - 1; i++) {
	            prev = prev.next;
	        }
	        
	        newNode.next = prev.next;
	        prev.next = newNode;
	        size++;
	    }
	    
	    public void deleteAtPosition(int pos) {
	        if (pos < 0 || pos >= size || head == null) return;

	        if (pos == 0) {
	            head = head.next;
	            if (head == null) tail = null; // List is now empty
	        } else {
	            Node prev = head;
	            for (int i = 0; i < pos - 1; i++) {
	                prev = prev.next;
	            }
	            
	            prev.next = prev.next.next;
	            // If we deleted the last node, update tail
	            if (prev.next == null) {
	                tail = prev;
	            }
	        }
	        size--;
	    }
	    
	    
	    public void display() {
	        if (head == null) {
	            System.out.println("The list is empty.");
	            return;
	        }

	        Node current = head;
	        System.out.print("List: ");
	        while (current != null) {
	            System.out.print(current.data + " -> ");
	            current = current.next;
	        }
	        System.out.println("null");

	        // Optional: Print head and tail for debugging
	        System.out.println("Head: " + head.data + " | Tail: " + tail.data);
	    }
	    
	    
	    public static void main(String[] args) {
			SinglyLinkedList list=new SinglyLinkedList();
			list.addFirst(10);
			list.addLast(30);
			list.addAtPosition(2, 90);
			list.deleteAtPosition(0);
			list.display();
		}
	    
	    
	}


