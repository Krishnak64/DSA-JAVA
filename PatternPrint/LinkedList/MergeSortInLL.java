public class MergeSortInLL{
  static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
      this.next = null;
    }
  }

  public static Node head;

  public static Node getMid(Node head){
    Node slow = head;
    Node fast = head.next; // start from one step ahead

    while(fast !=null && fast.next != null){
      slow = slow.next; // Move slow by 1
      fast = fast.next.next; // Move fast by 2
    }
    return slow; // Slow will be at the middle node
  }

  public static Node merge(Node head1, Node head2){
    Node dummy = new Node(-1); // Dummy node to simplify the merge process
    Node temp = dummy;

    while(head1 != null && head2 != null){
      if(head1.data <= head2.data){
        temp.next = head1;
        head1 = head1.next; // Move to the next node in head1
        temp = temp.next; // Move temp to the next node
      } else {
        temp.next = head2;
        head2 = head2.next; // Move to the next node in head2
        temp = temp.next; // Move temp to the next node
      }
    }

    while(head1 != null){
      temp.next = head1;
      head1 = head1.next; // Move to the next node in head1
      temp = temp.next; // Move temp to the next node
    }

    while(head2 != null){
      temp.next = head2;
      head2 = head2.next; // Move to the next node in head2
      temp = temp.next; // Move temp to the next node
    }

    return dummy.next; // Return the merged sorted list, skipping the dummy node
  }

  public static Node mergeSort(Node head){
    if(head==null || head.next==null){
      return head; // Base case: if the list is empty or has one node, it's already sorted
    }

    //find middle of the linked list
    Node mid = getMid(head);
    //left & right mergeSort
    Node rightHead  = mid.next;
    mid.next = null;
    Node left = mergeSort(head); // Sort the left half
    Node right = mergeSort(rightHead); // Sort the right half

    //merge the both sorted halves
    return merge(left,right);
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
     Node a = new Node(5);
     Node b = new Node(4);
     Node c = new Node(3);
     Node d = new Node(2);
     Node e = new Node(1);
     a.next = b;
     b.next = c;
     c.next = d;
     d.next = e;
     e.next = null;
     head = a;
      // 5 -> 4 -> 3 -> 2 -> 1

      printList();
      head = mergeSort(head);
      printList();
  }
}