package LinkedListTUF.FAQsMedium;

public class deleteMiddleNode {
    public static void main(String[] args) {
        
    }
    public Node deleteMiddle(Node head) {
        if(head == null || head.next == null) return null;
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node middle = slow;

        Node temp = head;
        while(temp.next != middle){
            temp = temp.next;
        }
        temp.next = middle.next;
        return head;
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