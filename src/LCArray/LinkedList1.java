package LCArray;

public class LinkedList1 {
	static class Node {
		int data;Node next;
		Node(int data){
			this.data=data;this.next=null;
		}
	}
	public static void printList(Node head) {
		Node current=head;
		while(current!=null) {
			System.out.print(current.data+"->");
			current=current.next;
		}
		System.out.print("null");
	}
	public static Node reverse(Node head) {
		Node prev=null;Node current=head;Node next=null;
		while(current!=null) {
			next=current.next;
			current.next=prev;
			prev=current;
			current=next;
		}
		return prev;
	}
	public static void main(String[] args) {
		Node head=new Node(1);head.next=new Node(2);head.next.next=new Node(3);head.next.next.next=new Node(4);
		printList(head);
		System.out.println("\nReversed");
		head=reverse(head);
		printList(head);
	}
}
