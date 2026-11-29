package LinkedListTUF.SinngleLL;

// import Patterns.star;

// import Patterns.star;

public class insertionInLL {
    public static void main(String[] args) {
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = null;

        print(head);

        head = insertAtHead(head, 100);

        print(head);

        head = insertAtTail(head, 200);

        print(head);

        head = insertAtKth(head, 400, 2);

        print(head);

        head = insertBeforeTheValue(head, 40, 500);

        print(head);
    }
    public static void print(Node head){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }

        System.out.println();
    }
    public static Node insertAtHead(Node head, int value){
        Node newNode = new Node(value);

        newNode.next = head;
        head = newNode;

        return head;
    }// tc -> O(1) sc -> O(1)
    
    public static Node insertAtTail(Node head, int value){
        if(head == null){
            Node newNode = new Node(value);
            head = newNode;
            return head;
        }
        if(head.next == null){
            Node newNode = new Node(value);
            head.next = newNode;
            return head;
        }
        Node newNode = new Node(value);
        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = null;

        return head;
    }// tc -> O(N) sc -> O(1)
    
    public static Node insertAtKth(Node head, int value, int k){
        if(k <= 0){
            return head;
        }
        if(k == 1){
            Node newNode = new Node(value);
            newNode.next = head;
            head = newNode;
            return head;
        }

        Node temp = head;
        for(int i = 1; i < k-1; i++){
            if(temp == null){
                return head;
            }
            temp = temp.next;
        }
        if(temp == null){
            return head;
        }

        Node newNode = new Node(value);
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }// tc -> O(N) sc -> O(1)

    public static Node insertBeforeTheValue(Node head, int x, int val){
        if(head.data == x){
            Node newNode = new Node(val);
            newNode.next = head;
            head = newNode;
        }

        Node newNode = new Node(val);
        Node temp = head;

        while(temp.next != null){
            if(temp.next.data == x){
                newNode.next = temp.next;
                temp.next = newNode;
                return head;
            }
            temp = temp.next;
        }
        return head;
    }// tc -> O(N) sc -> O(1)
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
// Insertion in Linked List
// Insertion means adding a new node to a LL