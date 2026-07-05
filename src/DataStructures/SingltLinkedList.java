package DataStructures;

import java.util.Scanner;

public class SingltLinkedList {

	Node root = null;
	public class Node {
		int data;
		Node link;
		
		Node(int data) {
			this.data = data;
			link = null;
		}
	}
	
	public void insertAtBegining(int i) {
		// TODO Auto-generated method stub
		
		Node temp = new Node(i);
		if(root == null) {
			root = temp;
		} else {
			temp.link = root;
			root = temp;
		}
		System.out.println("data inserted successfully");
	}
	
	public void insertAtNextNextOrLast(int i) {
		Node temp = new Node(i);
		if(root == null) {
			root = temp;
		} else {
			Node p = new Node(i);
			p = root;
			while(p.link != null) {
				p = p.link;
			}
			p.link = temp;
		}
	}
	
	public void displayAscendingOrder() {
		Node temp = root;
		while(temp != null) {
			System.out.println(temp.data);
			temp = temp.link;
		}
	}
	
	public void pairWiseSwaping() {
		Node p;
		Node q;
		Node temp;
		p = root;
		root = root.link;
		while(true) {
			q = p.link;
			if(q.link == null) {
				temp = null;
				p.link = null;
				q.link = p;
				break;
			} else {
				temp = q.link;
			}
			q.link = p;
			if(temp.link == null) {
				p.link = temp;
				break;
			}
//			if(temp == null) {
//				p.link = null;
//				break;
//			}
			p.link = temp.link;
			p = temp;
			System.out.println("size : ");
		}
	}
	
	public void swapNodes(int x, int y) {
		if(x == y)
			return;
		Node prevx = null;
		Node currx = root;
		while(currx != null && currx.data != x) {
			prevx = currx;
			currx = currx.link;
		}
		Node prevy = null;
		Node curry = root;
		while(curry != null && curry.data != y) {
			prevy = curry;
			curry = curry.link;
		}
		if(currx == null || curry == null) {
			return;
		}
		if(prevx != null) {
			prevx.link = curry;
		} else {
			root = curry;
		}
		
		if(prevy != null) {
			prevy.link = currx;
		} else {
			root = currx;
		}
		Node temp;
		temp = currx.link;
		currx.link = curry.link;
		curry.link = temp;
	}
	
	int length() {
		Node temp = root;
		int count = 1;
		while(temp.link != null) {
			temp = temp.link;
			count++;
		}
		return count;
	}
	
	public void deleteNodeBasedOnData() {
		Node temp = root;
		int data;
		int loc = 1;
		System.out.println("Enter the node Data need to deleted : ");
		Scanner sc = new Scanner(System.in);
		data = sc.nextInt();
		while(temp.link != null) {
			if(temp.data == data) {
				break;
			} else {
				temp = temp.link;
				loc++;
			}
		}
		System.out.println("The list length : "+length());
		if(loc > length()) {
			System.out.println("The given data not present in the list");
		}
		else if(loc == 1) {
			root = root.link;
			System.out.println("Root get deleted");
		}
		else {
			Node p;
			Node q;
			p = root;
			int i = 1;
			while(i < loc-1) {
				p = p.link;
				i++;
			}
			q = p.link;
			p.link = q.link;
			q.link = null;
			System.out.println("Middle or Last node get deleted");
		}
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SingltLinkedList sl = new SingltLinkedList();
		sl.insertAtBegining(10);
		sl.insertAtNextNextOrLast(20);
		sl.insertAtNextNextOrLast(30);
		sl.insertAtNextNextOrLast(40);
		sl.insertAtNextNextOrLast(50);
		sl.insertAtNextNextOrLast(60);
//		sl.displayAscendingOrder();
//		sl.pairWiseSwaping();
		
//		sl.swapNodes(10,60);
//		sl.displayAscendingOrder();
//		System.out.println("==============================");
//		sl.swapNodes(60,10);
//		sl.displayAscendingOrder();
//		System.out.println("==============================");
//		sl.swapNodes(20,30);
//		sl.displayAscendingOrder();
//		System.out.println("==============================");
//		sl.swapNodes(30,20);
//		sl.displayAscendingOrder();
//		System.out.println("==============================");
//		sl.swapNodes(20,40);
//		sl.displayAscendingOrder();
		
		sl.deleteNodeBasedOnData();
		sl.displayAscendingOrder();
		
		sl.deleteNodeBasedOnData();
		sl.displayAscendingOrder();
		
		sl.deleteNodeBasedOnData();
		sl.displayAscendingOrder();
		

	}
}
