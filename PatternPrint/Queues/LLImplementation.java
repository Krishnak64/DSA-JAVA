public class LLImplementation {
  static class Node {
    int data;
    Node next;
    Node(int data) {
      this.data = data;
    }
  }

    public static class Queue {
      static Node head = null;
      static Node tail = null;

    public static boolean isEmpty() {
      return head == null && tail == null;
    }

    //add
    public static void add(int x) {
      Node newNode = new Node(x);
      Node temp = head;
      if(isEmpty()) { // head == null
        tail = head = newNode;
        return;
      }
      tail.next = newNode;
      tail = newNode;
      
    }

    //remove
    public static int remove() {
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
      int front = head.data;
      if(head == tail) { 
        head = tail = null;
      }
      else {
        head = head.next;
      }
      return front;
    }

    //peak
    public static int peek(){
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
      
      return head.data;
    }
    
  }
  public static void main(String[] args) {
      Queue q = new Queue();
      q.add(3);
      q.add(5); 
      q.add(7);
      System.out.println(q.remove());
      q.add(8);
      System.out.println(q.remove());

      while(!q.isEmpty()) {
        System.out.println(q.peek());
        q.remove();
      }

  }
}