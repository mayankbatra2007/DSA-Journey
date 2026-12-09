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
    public LL01() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }// tc -> O(1)

    public void inserAtTail(int data) {
        Node newNode = new Node(data);

        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }// tc -> O(1)

    public void insertAtPosition(int data, int posn) {
        if (posn < 1 || posn > size + 1) {
            System.out.println("Insertion not posible at this position");
            return;
        }
        if (posn == 1) {
            insertAtHead(data);
            return;
        }
        if (posn == size + 1) {
            inserAtTail(data);
            return;
        }
        Node prevNode = head;
        for (int i = 1; i < posn - 1; i++) {
            prevNode = prevNode.next;
        }
        Node temp = prevNode.next;
        Node newNode = new Node(data);
        prevNode.next = newNode;
        newNode.next = temp;

        size++;
    }// tc -> O(N)

    public boolean search(int target) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == target)
                return true;
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)

    public int findPosition(int target) {
        int idx = 1;
        Node temp = head;

        while (temp != null) {
            if (temp.data == target)
                return idx;
            temp = temp.next;
            idx++;
        }
        return -1;
    }// tc -> O(N)

    public void updateAtPosn(int posn, int value) {
        if (posn < 1 || posn > size)
            return;

        Node temp = head;
        int idx = 1;
        while (temp != null) {
            if (idx == posn) {
                temp.data = value;
                return;
            }
            temp = temp.next;
            idx++;
        }
    }// tc -> O(N)

    public boolean updateAtValue(int oldValue, int newValue) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)

    public void deleteHead() {
        if (head == null) {
            System.out.println("LL is empty");
            return;
        }
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
    }

    public void deleteTail() {
        if (head == null) {
            return;
        }
        if (head == tail) {
            head = tail = null;
            size--;
            return;
        }
        Node temp = head;
        int i = 1;
        while (i != size - 2) {
            temp = temp.next;
            i++;
        }
        temp.next = null;
        tail = temp;
        size--;
    }// tc -> O(N)

    public void deleteAtPosition(int posn) {
        if (posn < 1 || posn > size)
            return;
        if (posn == 1)
            deleteHead();
        if (posn == size)
            deleteTail();
        Node prev = head;
        int i = 1;
        while (i != posn - 1) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        size--;
    }// tc -> O(N)

    public boolean deleteValue(int target) {
        if (head == null)
            return false;
        if (head.data == target) {
            deleteHead();
            return true;
        }
        Node temp = head;
        while (temp != null) {
            if (temp.next.data == target) {
                temp.next = temp.next.next;
                if(temp.next == null) {
                tail = temp;
                }
                size--;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }// tc -> O(N)

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
