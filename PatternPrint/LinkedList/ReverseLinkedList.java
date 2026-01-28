public class ReverseLinkedList{
  public static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
    }
  }

 public static Node head;
 public static Node tail;


  public static void reverse(){  // 3 VARIABLE 4 LINE
    Node prev = null;
    Node curr = tail = head;
    Node next ;
    while(curr != null){
      next = curr.next; // sore next node
      curr.next = prev; // reverse the line
      prev = curr; // move prev to current
      curr = next;
    }
    head = prev; // move head to prev
  }

   public static void print(){
       // Print the reversed list
     Node temp = head;
     while (temp != null) {
         System.err.print(temp.data + " ");
         temp = temp.next;
     }
     System.err.println();
   }
  public static void main(String[] args) {
     Node a = new Node(15);
     Node b = new Node(21);
     Node c = new Node(34);
     Node d = new Node(14);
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