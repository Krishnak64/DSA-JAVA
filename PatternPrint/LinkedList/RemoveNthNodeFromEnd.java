public class RemoveNthNodeFromEnd{
  public static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
    }
  }
  public static Node head;
  public static Node tail;


  public static int getNthNodeFromLast(Node head, int idx){
    int size = 0;
    Node temp = head;
    while(temp != null){
      size++;
      temp = temp.next;
    }
    temp = head;
    int m = size - idx + 1;

    for(int i=1;i<m;i++){
       temp = temp.next;
    }
     return temp.data;
  }

  //Iterative Approach
  public static void removeNthNodeFromLast(Node head, int idx){ // 1 base indexing , T.C --> O(n), S.C --> O(1)
    int size = 0;
    Node temp = head;
    while(temp != null){
      size++;
      temp =temp.next;
    }

    if(idx == size){  // first node 
      head = head.next;
      return;
    }
    temp = head;
    int i = 1;
    int m = size - idx ;

    while(i < m){
       temp = temp.next;
       i++;
    }
     temp.next = temp.next.next;
     return;
  }
  public static void display(Node head){
      Node temp = head;
      while(temp!=null){
        System.out.print(temp.data + " ");
        temp = temp.next;
      }
      System.out.println( );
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
     removeNthNodeFromLast(head, 2);
     display(head);
  }
}