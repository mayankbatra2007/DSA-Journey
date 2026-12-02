package LinkedListTUF.FAQsMedium;

public class lengthofLoop {
    public static void main(String[] args) {
        
    }
    public int findLengthOfLoop(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;

                if(slow == fast){
                    Node temp = slow.next;
                    int length = 1;

                    while(temp !=slow){
                        temp = temp.next;
                        length++;
                    }
                    return length;
                }
            }
        }// tc -> O(N)
        return 0;
    }
}
