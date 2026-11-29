package LinkedListTUF.SinngleLL;

public class deletionInLL {
    public static void main(String[] args) {
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);
        Node fifth = new Node(50);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        fifth.next = null;

        head = deleteHead(head);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();

        head = deleteTail(head);
        temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();

        head = deleteKth(head, 1);
        temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();

        head = deleteValue(head, 40);
        temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    // Deletion Of Head in LL
    // Move head to next node
    public static Node deleteHead(Node head){
        if(head == null){
            return null;
        }
        head = head.next;
        return head;
    }// tc -> O(1), sc -> O(1)

    // Deletion of Tail of LL
    // Reach sec last node and chnage its next to null and tail = seclast node
    public static Node deleteTail(Node head){
        if(head == null || head.next == null){
            return null;
        }

        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }// tc-> O(N), sc -> O(1)

    // Delete the node at Posn K(1-based)
    // reach before the index k, and chabge its ref next to next node
    public static Node deleteKth(Node head, int k){
        if(head == null || k <= 0){
            return head;
        }
        if(k == 1){
            return head.next;
        }
        Node temp = head;
        for(int i = 1; i < k-1; i++){
            if(temp.next == null){
                return null;
            }
            temp = temp.next;
        }
        if(temp.next != null){
            temp.next = temp.next.next;
        }
        return head;
    }// tc -> O(N), sc -> O(1)

    // Delete the ele with value x
    public static Node deleteValue(Node head, int x){
        if(head == null) return null;

        if(head.data == x){
            return head.next;
        }

        Node temp = head;
        while(temp.next != null){
            if(temp.next.data == x){
                temp.next = temp.next.next;
                return head;
            }
            temp = temp.next;
        }
        return head;
    }// tc -> O(N), sc -> O(1)
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
// Deletion in Linked List
// Deletion means removing a node from the linked list
// we change the references connecting nodes.