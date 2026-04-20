
//In singly linear linked list implement following operations. i. insert a new node after a given data ii.
//insert a new node before a given data
public class assignNo2 {
	
	public static void main(String[] args) {
		InsertNode in=new InsertNode();
		in.addLast(10);
		in.addLast(20);
		in.addLast(30);
		in.addLast(40);
		in.addLast(50);
		
		in.insertAfter(2, 30);
		in.display();
	in.insertBefore(1, 30);
	in.insertBefore(4,20);
	in.insertAfter(5, 40);
		in.display();
	}
	
	
	
	
	

}
