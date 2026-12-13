package LinkedListCodeHelp;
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
public class reverseLL {
    public static void main(String[] args) {
        
    }
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }// tc -> O(n)
    public ListNode reverseRec(ListNode head){
        ListNode prev  = null;
        ListNode curr = head;
        ListNode ans = solve(prev, curr);
        return ans;
    }
    public ListNode solve(ListNode prev, ListNode curr){
        if(curr == null){
            return prev;
        }
        ListNode forward = curr.next;
        curr.next = prev;
        prev = curr;
        curr = forward;

        ListNode ans = solve(prev, curr);
        return ans;
    }
}
