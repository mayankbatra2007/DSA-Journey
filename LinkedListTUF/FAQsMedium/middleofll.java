package LinkedListTUF.FAQsMedium;

import LinkedListTUF.FAQsMedium.Node;

public class middleofll {
    public static void main(String[] args) {
        
    }
    public Node middleOfLinkedList(Node head) {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }// tc -> O(N)
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}