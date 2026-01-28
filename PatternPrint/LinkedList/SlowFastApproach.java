
public class SlowFastApproach{
    public static class Node{
      int data;
      Node next;
      Node(int data){
        this.data = data;
      }
  }
  public static Node head;
  public static Node tail;

  public static Node findMid(Node head){
    Node slow = head;
    Node fast = head;

    while(fast != null && fast.next !=null){
      slow = slow.next; // Move slow by 1
      fast = fast.next.next; // Move fast by 2
    }
    return slow; // Slow will be at the middle node
 }

   public static void main(String[] args) {
     Node a = new Node(1);
     Node b = new Node(2);
     Node c = new Node(3);
     Node d = new Node(3);
     Node e = new Node(1);
     a.next = b;
     b.next = c;
     c.next = d;
     d.next = e;
     e.next = null;
     head = a;
     tail = e;
    
  }
}