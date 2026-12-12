package LinkedListCodeHelp;

public class LL02 {
    static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    private Node head;
    private Node tail;
    private int size;

    LL02(){
        this.head = null;
        this.tail = null;
        this.size  = 0;
    }
    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }// tc -> O(1)
    public void insertAtTail(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }// tc -> O(1)
    public void insertAtPosn(int posn, int data){
        Node newNode = new Node(data);
        if(posn > size+1){
            return;
        }
        if(posn == 1){
            insertAtHead(data);
            return;
        }
        if(posn == size+1){
            insertAtTail(data);
            return;
        }
        Node temp = head;
        for(int i = 1; i < posn-1 && temp.next != null; i++){
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next.prev = newNode;
        newNode.prev = temp;
        temp.next = newNode;
        size++;
    }// tc -> O(N)
    public boolean search(int target){
        if(head == null){
            return false;
        }
        Node temp = head;
        while(temp != null){
            if(temp.data == target){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)
    public boolean updateVal(int oldVal, int newVal){
        if(head == null) return false;
        Node temp = head;
        while(temp != null){
            if(temp.data == oldVal){
                temp.data = newVal;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)
    public void deleteAtHead(){
        if(head == null){
            return;
        }
        if(head.next == null){
            head = null;
            size--;
            return;
        }
        head = head.next;
        head.prev = null;
        size--;
    }// tc -> O(1)
    public void deleteTail(){
        if(head == null && tail == null){
            return;
        }
        if(head.next == null){
            tail = null;
            head = null;
            size--;
            return;
        }
        Node tailPrev = tail.prev;
        tailPrev.next = null;
        tail.prev = null;
        tail = tailPrev;
        size--;
    }// tc -> O(1)
    public void deletePosn(int posn){
        if(posn < 1 || posn > size)return;
        if(posn == 1){
            deleteAtHead();
            return;
        }
        if(posn == size){
            deleteTail();
            return;
        }
        Node temp =head;
        for(int i = 1; i < posn-1; i++){
            temp = temp.next;
        }
        Node prevNode = temp;
        Node nextNode = temp.next;
        Node nextNextNode = nextNode.next;
        prevNode.next = nextNextNode;
        nextNextNode.prev = prevNode;
        nextNode.prev = null;
        nextNode.next = null;
    }// tc -> O(N)
    public void traverseForward(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }
    public void traverseBackward(){
        Node temp = tail;
        while(temp != null){
            System.out.println(temp.data+" ");
            temp = temp.prev;
        }
    }
    public static void main(String[] args) {
        
    }
}
