package LinkedListTUF.FAQsMedium;

// import LinkedListTUF.FAQsMedium.Node;

public class llPalindrome {
    public static void main(String[] args) {
        
    }   
    public static boolean isPalindrome(Node head) {
        Node slow = head;
        Node fast = head;
        // / find mid
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = slow;
        // rev second secondHalf
        Node prev = null;
        Node curr = secondHalf;

        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // compare
        Node left = head;
        Node right = prev;

        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right =  right.next;
        }
        return true;
    }// tc -> O(N)
}
