package LinkedListTUF.LogicBuilding;

public class deletenthfromend {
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

        head = removeNthFromEnd(head, 2);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static Node removeNthFromEnd(Node head, int n) {
        int size = 0;
        Node temp = head;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        if(n == size){
            head = head.next;
            return head;
        }

        int dltIdx = size - n;

        int i = 1;
        temp = head;
        while(i < dltIdx){
            temp = temp.next;
            i++;
        }
        temp.next = temp.next.next;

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