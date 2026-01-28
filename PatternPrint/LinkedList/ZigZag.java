public class ZigZag{

  public static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
    }
  }
  public static Node head;

  public static void zigZag(){
    // find middle of the linked list
    Node slow = head;
    Node fast = head.next; // Start fast from one step ahead

    while(fast != null && fast.next != null){
      slow = slow.next; // Move slow by 1
      fast = fast.next.next; // Move fast by 2
    }
    Node mid = slow; // Mid will be at the middle node

    // reverse 2nd half of the linked list

    Node curr = mid.next;
    mid.next = null; // Split the list into two halves
    Node prev = null;
    Node next;
    while(curr != null){
      next = curr.next;
      curr.next = prev; // Reverse the link
      prev = curr; // Move prev to current
      curr = next; // Move current to next
    }

    Node left = head; // Start from the head of the first half
    Node right = prev; // Start from the head of the reversed second half
    Node nextL, nextR;

    // alt merge -- zig zag merge
    while(left !=null && right != null){
      nextL = left.next; // Store next node in left half
      left.next = right; // Link left to right

      nextR = right.next; // Store next node in right half
      right.next = nextL; // Link right to the next node in left half

      left = nextL; // Move to the next node in left half
      right = nextR; // Move to the next node in right half
    }

  }

  public static void printList( ){
    Node current = head;
    while(current != null){
      System.out.print(current.data +"->");
      current = current.next;
    }
    System.out.println("null");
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

  printList();
  zigZag();
  printList();
 }
}