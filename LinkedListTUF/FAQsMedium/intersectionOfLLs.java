package LinkedListTUF.FAQsMedium;

public class intersectionOfLLs {
    public static void main(String[] args) {
        
    }
    public Node getIntersectionNode(Node headA,Node headB) {
        Node pA = headA;
        Node pB = headB;

        while(pA != pB){
            if(pA == null){
                pA = headB;
            }
            else{
                pA = pA.next;
            }

            if(pB == null){
                pB = headA;
            }
            else{
                pB = pB.next;
            }
        }
        return pA;
    }
}
// n-> length of LLA
// m -> length of LLB
// tc -> O(n + m)