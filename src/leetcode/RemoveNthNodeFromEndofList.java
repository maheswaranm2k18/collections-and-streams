package leetcode;

import java.util.Scanner;

public class RemoveNthNodeFromEndofList {

	public class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
			next = null;
		}
	}
	
	Node root = null;


void insertAtBegining(int i) {
	Node temp = new Node(i);
	if(root == null) {
		root = temp;
	}
	else {
		temp.next = root;
		root = temp;
	}
}

void insertAtLast(int i) {
	Node temp = new Node(i);
	if(root == null) {
		root = temp;
	} else {
		Node p;
		p = root;
		while(p.next != null) {
			p = p.next;
		}
		p.next = temp;
	}
}

void displayIntersationOrder() {
	Node temp = root;
	while(temp != null) {
		System.out.print(temp.data+"-> ");
		temp = temp.next;
	}
}

void deleteNodeAtReverseOrder(int value) {
	Node temp = root;
	int count = 0;
	int  diff = length() - value;
	if(value == length()) {
		root = root.next;
		displayIntersationOrder();
		return;
	}
	while(count < diff-1 && temp != null) {
		temp = temp.next;
		count++;
	}
	Node p = temp.next;
	System.out.println("temp -> data "+temp.data);
	System.out.println("p -> data "+p.data);
	temp.next = p.next;
	p.next = null;
	displayIntersationOrder();
}

int length() {
	Node temp = root;
	int count = 0;
	while(temp != null) {
		count++;
		temp = temp.next;
	}
	return count;
}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RemoveNthNodeFromEndofList sn = new RemoveNthNodeFromEndofList();
		sn.insertAtBegining(10);
		sn.insertAtLast(20);
		sn.insertAtLast(30);
		sn.insertAtLast(40);
		sn.insertAtLast(50);
		sn.displayIntersationOrder();
		int length = sn.length();
		System.out.println();
		System.out.println(length);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value : ");
		int a = sc.nextInt();
		sn.deleteNodeAtReverseOrder(a);
		
		
	}

}
