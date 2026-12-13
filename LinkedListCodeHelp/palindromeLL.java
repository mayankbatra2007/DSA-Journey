package LinkedListCodeHelp;

public class palindromeLL {
    public ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null){
            fast = fast.next;
            if(fast != null){
                fast = fast.next;
                slow = slow.next;
            }
        }
        return slow;
    }// tc -> O(N)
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
    public boolean palindrome(ListNode head){
        if(head == null)return true;
        if(head.next == null) return true;
        
        ListNode list2 = middleNode(head);

        // sep list2
        ListNode temp = head;
        while(temp.next != list2){
            temp = temp.next;
        }
        temp.next = null;

        ListNode head2 = reverse(list2);

        ListNode temp1 = head;
        ListNode temp2 = head2;

        while(temp1 != null && temp2 != null){
            if(temp1.data != temp2.data){
                return false;
            }
            else{
                temp1 = temp1.next;
                temp2 = temp2.next;
            }
        }
        return true;
    }// tc -> O(N)
}
// mid point
// list1 list2
// rev list2
// compare list1 to list2