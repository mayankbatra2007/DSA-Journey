package LinkedListTUF.SinngleLL;

public class IntroToLL {
    public static void main(String[] args) {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;

        Node head = first;
        System.out.println(head.data);
        System.out.println(head.next);
    }
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
// LL -> Linear DS where eles are stored in Individual Objects called Nodes
// Nodes are not required to Stored next to each other in memory.
// Each Node stores:
// Data -> the value 
// Next -> a ref to next node

// head -> ref points to the first node in the LL
// head -> use to access the entire LL by traversal through next
// tail -> ref points to the last node in the LL