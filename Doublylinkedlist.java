public class Doublylinkedlist {
    
}

package Linked;

public class douLinkedlist {

    public class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;   // ✅ FIX
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addfiest(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            return;
        }

        newnode.next = head;
        head.prev = newnode;
        head = newnode;
    }

    public void addlast(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            return;
        }

        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
    }

    public void midnode(int data) {
        Node newnode = new Node(data);

        int sz = 0;
        Node temp = head;
        while (temp != null) {
            sz++;
            temp = temp.next;
        }

        int mid = sz / 2;
        Node temp1 = head;

        for (int i = 0; i < mid - 1; i++) {
            temp1 = temp1.next;
        }

        newnode.next = temp1.next;
        newnode.prev = temp1;

        if (temp1.next != null) {
            temp1.next.prev = newnode;
        } else {
            tail = newnode;
        }

        temp1.next = newnode;
    }

    public void addmid(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            return;
        }

        int s = 0;
        Node temp = head;
        while (temp != null) {
            s++;
            temp = temp.next;
        }

        int mid = s / 2;
        Node temp1 = head;

        for (int i = 0; i < mid - 1; i++) {
            temp1 = temp1.next;
        }

        newnode.next = temp1.next;
        newnode.prev = temp1;

        if (temp1.next != null) {
            temp1.next.prev = newnode;
        } else {
            tail = newnode;
        }

        temp1.next = newnode;
    }

    public void Display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void removefirst() {
        if (head == null) return;

        if (head == tail)
