package LinkedListTUF.DoublyLL;

import java.util.List;

class ListNode {
    public int data;
    public ListNode prev;
    public ListNode next;
    // public ListNode();
    public ListNode(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
    public ListNode(int data, ListNode prev, ListNode next){
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
};
public class convertarraytoLL {
    public static void main(String[] args) {
        
    }
    public ListNode arrayToDoublyLinkedList(List<Integer> arr) {
        // Your code goes here
        if(arr.size() == 0) return null;
        ListNode head = new ListNode(arr.get(0));
        ListNode temp = head;
        for(int i = 1; i < arr.size(); i++){
            ListNode newNode = new ListNode(arr.get(i));
            newNode.prev = temp;
            temp.next = newNode;
            temp = newNode;
        }
        return head;
    }
}
// tc -> O(N)
// sc -> O(N) for new nodes