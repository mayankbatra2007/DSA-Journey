package LinkedListCodeHelp;

public class kthNodefromEndLL {
    public int kthNodeFromEnd(ListNode head, int k){
        ListNode prev = head;
        ListNode curr = head;
        for(int i = 1; i <= k; i++){
            curr = curr.next;
        }

        while(curr != null){
            curr = curr.next;
            prev = prev.next;
        }

        int val = prev.data;
        return val;
    }// tc -> O(N)
}
