
public class Basic {

    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size = 0; // 1st approach of printing size

    public static void addFirst(int data) { // O(1)
        //step 1 = creating a new node
        Node newNode = new Node(data);
        //step 2 = check if the linked list is empty 
        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }
        //step3 = newNode next = head;
        newNode.next = head;
        size++;
        //step4 = head = newNode;
        head = newNode;
    }

    public static void addLast(int data) { // using tail pointe r O(1)
        //step1 = creating a new node
        Node temp = new Node(data);
        //step 2 = check if the linked list is empty
        if (head == null) {
            head = tail = temp;
            size++;
            return;
        } else {
            tail.next = temp;
            tail = temp;
            size++;
        }
    }

    public static void addLast2(int data) { // without using tail pointer O(n)
        Node temp = new Node(data);
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = temp;
        size++;
    }

    public static void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void insertAtPosition(int idx, int val) { // 1st approach
        Node t = new Node(val);
        Node temp = head;
        if (idx == 0) {
            addFirst(val);
            return;
        } else if (idx < 0 || idx > size()) {
            System.out.println("Invalid index");
            return;
        } else if (idx == size()) {
            addLast(val);
            return;
        }

        for (int i = 1; i < idx - 1; i++) {
            temp = temp.next;
        }
        t.next = temp.next;
        temp.next = t;
        size++;
    }

    public static int size() { // 2nd approach of printing size
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void insertAtPosition2(int idx, int data) { // 2 approach
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        //i = idx - 1; temp -> next
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static int deleteFirst() {
        int val = head.data;
        if (head == null) {
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        } else if (size() == 1) {
            size = 0;
            head = tail = null;
            return val;
        }
        head = head.next;
        size--;
        return val;
    }

    public static int deleteLast() {
        int val = head.data;
        if (head == null) {
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        } else if (size() == 1) {
            size = 0;
            head = tail = null;
            return val;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        size--;
        return val;
    }

    public static void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while (curr != null) {
            next = curr.next; // sore next node
            curr.next = prev; // reverse the line
            prev = curr; // move prev to current
            curr = next;
        }
        head = prev; // move head to prev
    }

    public static void main(String[] args) {
        Basic ll = new Basic();
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addLast(40);
        ll.addLast(50);
        ll.addLast2(60);
        ll.printList();
        System.out.println(ll.size);
        ll.insertAtPosition2(3, 100);
        deleteFirst();
        ll.printList();
        System.out.println(ll.size());
        ll.reverse();
        ll.printList();
    }
}
