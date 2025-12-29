package Linked;

public class Circular {

    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;

    public void addfirst(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            newnode.next = head;
            return;
        }

        newnode.next = head;
        tail.next = newnode;
        head = newnode;
    }

    public void addlast(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            newnode.next = head;
            return;
        }

        tail.next = newnode;
        newnode.next = head;
        tail = newnode;
    }

    public void addmid(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            newnode.next = head;
            return;
        }

        int sz = 1;
        Node temp = head;

        while (temp.next != head) {
            sz++;
            temp = temp.next;
        }

        int mid = sz / 2;

        temp = head;
        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        newnode.next = temp.next;
        temp.next = newnode;

        if (temp == tail) {
            tail = newnode;
        }
    }

    public void deletefirst() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
            return;
        }

        head = head.next;
        tail.next = head;
    }

    public void deletelast() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
            return;
        }

        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }

        temp.next = head;
        tail = temp;
    }

    public void deletemid() {
        if (head == null || head.next == head) {
            head = tail = null;
            return;
        }

        int sz = 1;
        Node temp = head;

        while (temp.next != head) {
            sz++;
            temp = temp.next;
        }

        int mid = sz / 2;

        temp = head;
        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
    }

    public void Display() {
        if (head == null) return;

        Node temp = head;
        do {
            System.out.print(temp.data + "->");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        Circular c = new Circular();
        c.addfirst(0);
        c.addfirst(10);
        c.addlast(3);
        c.addmid(4);
        c.deletefirst();
        c.deletelast();
        c.deletemid();
        c.Display();
    }
}
