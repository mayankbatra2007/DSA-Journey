package LinkedListTUF.DoublyLL;

public class deletetail {
    public static void main(String[] args) {
        
    }
    public ListNode deleteTail(ListNode head) {
        // Your code goes here
        if(head == null || head.next == null){
            return null;
        }
        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        ListNode tail = temp;
        ListNode tailPrev = tail.prev;
        tailPrev.next = null;
        tail.prev = null;
        return head;
    }// tc -> O(N)
}
