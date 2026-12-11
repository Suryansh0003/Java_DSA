package DSa;

public class Singily_linkedList {

	Node head = null;

	class Node {
		String data;
		Node next;

		Node(String data) {
			this.data = data;
			this.next = null;

		}

	}

	public void addfirst(String data) {
		
		Node newnode = new Node(data);
		if(head ==null) {
			head = newnode;
			return;
		}
		
			newnode.next = head;
			head = newnode;
			
	}
	public void addLast(String data) {
		Node newNode = new Node(data);

		if (head == null) {
			head = newNode;
			return;
		}
		Node currNode = head;
		while (currNode.next != null) {
			currNode = currNode.next;

		}
		currNode.next = newNode;

	}

	public void printList() {
		if (head == null) {
			System.out.println("list is empty");
			return;
		}

		Node currNode = head;

		while (currNode != null) {
			System.out.print(currNode.data + "-->");
			currNode = currNode.next;
		}

		System.out.println("null");

	}

	public static void main(String[] args) {

		Singily_linkedList s = new Singily_linkedList();
		s.addFirst("C");
		s.addFirst("B");
		s.addFirst("A");
		s.addLast("D");
		s.printList();

	}
}
