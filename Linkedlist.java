package Linked;

public class Doublylinked {

    //  NODE Declaration
    public static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // ================= ADD FIRST =================
    public void addfirst(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            return;
        }

        newnode.next = head;
        head.prev = newnode;
        head = newnode;
    }

    // ================= ADD LAST =================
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

    // ================= ADD MIDDLE =================
    public void addmid(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = tail = newnode;
            return;
        }

        // find size
        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        int mid = size / 2;
        temp = head;

        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        newnode.next = temp.next;
        newnode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newnode;
        } else {
            tail = newnode;
        }

        temp.next = newnode;
    }

    // ================= REMOVE FIRST =================
    public void removefirst() {
        if (head == null) {
            System.out.println("DLL is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }

    // ================= REMOVE LAST =================
    public void removelast() {
        if (head == null) {
            System.out.println("DLL is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            return;
        }

        tail = tail.prev;
        tail.next = null;
    }

    // ================= REMOVE MIDDLE (BY INDEX) =================
    public void removeMid(int index) {
        if (head == null || index <= 0) {
            return;
        }

        Node temp = head;

        for (int i = 1; i < index && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        if (temp == head) {
            removefirst();
            return;
        }

        if (temp == tail) {
            removelast();
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

    // ================= REVERSE =================
    public void reverse() {
        Node curr = head;
        Node temp = null;

        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }

        // swap head & tail
        Node swap = head;
        head = tail;
        tail = swap;
    }

    // ================= DISPLAY =================
    public void display() {
        Node temp = head;
        System.out.print("head");
        while (temp != null) {
            System.out.print("<->" + temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // ================= BACKWARD TRAVERSAL =================
    public void backwardtraversal() {
        Node temp = tail;
        System.out.print("null");
        while (temp != null) {
            System.out.print("<->" + temp.data + "<->");
            temp = temp.prev;
        }
        System.out.println("head");
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        Doublylinked dll = new Doublylinked();

        dll.addfirst(10);
        dll.addfirst(20);
        dll.addfirst(30);
        dll.addlast(40);
        dll.addmid(25);

        dll.display();
        dll.backwardtraversal();

        dll.removeMid(3);
        dll.display();

        dll.reverse();
        dll.display();
    }
}
