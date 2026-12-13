package LinkedListCodeHelp;

public class removeduplicatesfromLL {
    // sorted LL
    public ListNode deleteDuplicates(ListNode head){
        if(head == null) return head;
        if(head.next == null) return head;

        ListNode prev = head;
        ListNode curr = head.next;

        while(curr != null){
            if(prev.data != curr.data){
                prev = prev.next;
                curr = curr.next;
            }
            else{
                prev.next = curr.next;
                curr = curr.next;
            }
        }
        return head;
    }// tc-> O(N)
}
