public class Cycle{
  // Floyd's Cycle Detection Algorithm (Tortoise and Hare)
   static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
      this.next = null;
    }
  }

  public static Node head;

  public static boolean isCycle(){
    Node slow = head;
    Node fast = head;
    while(fast != null && fast.next != null){
      slow = slow.next; // Move slow by 1
      fast = fast.next.next; // Move fast by 2
      if(slow == fast){
        return true; // Cycle detected
      }
    }
    return false; // No cycle detected
  }
  public static void main(String[] args) {
      head = new Node(1);
      head.next = new Node(2);
      head.next.next = new Node(3);
      head.next.next.next = new Node(4);
      head.next.next.next.next = head; // Creating a cycle for testing
      // 1 -> 2 -> 3 -> 4 -> 1 (cycle)
      System.out.println("Is there a cycle in the linked list? " + isCycle());
  }
}