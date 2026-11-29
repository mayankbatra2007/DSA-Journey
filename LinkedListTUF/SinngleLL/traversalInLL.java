package LinkedListTUF.SinngleLL;

public class traversalInLL {
    public static void main(String[] args) {
        Node head = new Node(10);
        Node sec = new Node(20);
        Node third = new Node(30);

        head.next = sec;
        sec.next = third;

        traverse(head);
    }
    public static void traverse(Node head){
        if(head == null) System.out.println("LL is Empty");
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
    }
    public static int lengthOfLL(Node head){
        if(head == null){
            return 0;
        }
        if(head.next == null){
            return 1;
        }
        Node temp = head;
        int length = 0;
        while(temp != null){
            length++;
            temp = temp.next;
        }
        return length;
    }// tc -> O(N)
}

// Visiting every Node one by one starting from head
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

// Create temp for Ref
// Intailise with head
// while temp != null
//     print temp.data
//     temp = temp.next;
// TC -> O(N), SC -> O(1)
// N -> no of nodes 