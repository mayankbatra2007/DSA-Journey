package LinkedListCodeHelp;

public class LL01 {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // constructor
    public LL01(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
    }// tc -> O(1)
    public void inserAtTail(int data){
        Node newNode = new Node(data);

        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }// tc -> O(1)
    public void insertAtPosition(int data, int posn){
        if(posn < 1 || posn > size+1){
            System.out.println("Insertion not posible at this position");
            return;
        }
        if(posn == 1){
            insertAtHead(data);
            return;
        }
        if(posn == size+1){
            inserAtTail(data);
            return;
        }
        Node prevNode = head;
        for(int i = 1; i < posn-1; i++){
            prevNode = prevNode.next;
        }
        Node temp = prevNode.next;
        Node newNode = new Node(data);
        prevNode.next = newNode;
        newNode.next = temp;

        size++;
    }// tc -> O(N)
    public boolean search(int target){
        Node temp = head;
        while(temp != null){
            if(temp.data == target) return true;
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    
}
