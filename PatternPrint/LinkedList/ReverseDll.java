public class ReverseDll{
  
  public static Node head;
  public static Node tail;
  public static int size;

  static class Node {
    int data;
    Node next;
    Node prev;
    Node(int data) {
      this.data = data;
      this.next = null;
      this.prev = null;
    }

  }

  public static void print(){
    Node temp = head;
    while(temp != null){
      System.out.print(temp.data + " <-> ");
      temp = temp.next;
    }
    System.out.println("null");
  }

// reverse the doubly linked list
public static void reverse(){
   Node prev = null;
   Node curr = head;
   Node next;
   while(curr != null){
     next = curr.next; // store next node
     curr.next = prev; // rverse the link
     curr.prev = next; // reverse the prev link
     prev = curr;
     curr = next; // move th next node
   }
   head = prev; // move head to prev
}
  public static void main(String[] args) {
     Node a = new Node(1);
     Node b = new Node(2);
     Node c = new Node(3);
     Node d = new Node(4);
     Node e = new Node(5);
     a.next = b;
     b.next = c;
     c.next = d;
     d.next = e;
     e.next = null;
     head = a;
     tail = e;
     
     print();
     reverse();
     print();
  }
}