public class RemoveCycle {
    static class Node {
        int data;
        Node next;
        Node(int data) {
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

    public static void removeCycle() {
      // detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next; // Move slow by 1
            fast = fast.next.next; // Move fast by 2
            if (slow == fast) {
                cycle = true; // Cycle detected
                break;
            }
        }
        if(cycle == false){
          System.out.println("No cycle detected");
          return; // No cycle to remove
        }
        

        // find meeting point
        slow  = head;
        Node prev = null; // last node
        while(slow != fast){
          prev = fast; // keep track of the last node
          slow = slow.next; // Move slow by 1
          fast = fast.next; // Move fast by 1
        }

        // removing cycle -> last node's next should be null
        prev.next = null;
    }

    public static void main(String[] args) {
        head = new Node(1);
        Node temp = new Node(2);
        head.next = temp;
        head.next.next = new Node(4);
        head.next.next.next = temp; 
        System.out.println("Is there a cycle in the linked list? " + isCycle());
        removeCycle();
        System.out.println("Is there a cycle in the linked list after removal? " + isCycle());
    }
}