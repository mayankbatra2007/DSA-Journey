package LinkedListTUF.FAQsHard;

class Solution {
    public Node reverseKGroup(Node head, int k) {

        if (head == null || k == 1) {
            return head;
        }

        Node dummy = new Node(0);
        dummy.next = head;

        Node groupPrev = dummy;

        while (true) {

            // Step 1: Check if k nodes are available
            Node kth = groupPrev;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            if (kth == null) {
                break;
            }

            // Step 2: Store the next group
            Node groupNext = kth.next;

            // Step 3: Reverse current group
            Node prev = groupNext;
            Node curr = groupPrev.next;

            while (curr != groupNext) {
                Node next = curr.next;

                curr.next = prev;
                prev = curr;
                curr = next;
            }

            // Step 4: Connect reversed group
            Node temp = groupPrev.next;

            groupPrev.next = kth;

            groupPrev = temp;
        }

        return dummy.next;
    }
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}