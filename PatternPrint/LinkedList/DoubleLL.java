public class DoubleLL{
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

    // addFirst
    public static void addFirst(int data){
         Node newNode = new Node(data);
        size++;
          if(head == null){
            head = tail = newNode;
            return;
          } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
          }
    }

  // addLast
  public static void addLast(int data){
    Node newNode = new Node(data);
    size++;
    if(head == null){
      head = tail = newNode;
      return;
    } else {
       tail.next = newNode;
       newNode.prev = tail;
       tail = newNode;
    }
  }

  // removeFirst
  public static int deleteFirst(){
   
    if(head == null){
      System.out.println("List is empty");
      return Integer.MIN_VALUE;
    }
    if(size == 1){
      int val = head.data;
      head = tail = null;
      size --;
      return val;
    }
    size--;
    int val = head.data;
    head = head.next;
    head.prev = null;
    return val;
  }

  // removeLast
  public static int deleteLast(){
    if(head == null){
      System.out.println("List is Empty");
      return Integer.MIN_VALUE;
    }
    
    size--;
    
    // for last node
    int val = tail.data;
    tail = tail.prev;
    tail.next = null;
    return val;
  }
  
  public static void print(){
    Node temp = head;
    while(temp != null){
      System.out.print(temp.data + " <-> ");
      temp = temp.next;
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
     tail = e;
     addFirst(8);
     addLast(9);
     System.err.println(deleteFirst());
     System.err.println(deleteLast());
      print();
  }
}