public class IterativeSearch{
  public static class Node{
    int data;
    Node next;
    Node(int data){
      this.data = data;
    }
  }
   public static Node head;
   public static Node tail;

public static void iterativeSearch(Node head, int val){
    Node temp = head; // 0 base indexing
    int i = 0;
    while(temp != null){
      if(temp.data == val){
        System.out.println(i);
        break;
      } 
       if(temp.next == null){
        System.out.println("not possible");
      }
      i++;
       temp = temp.next;
    }
}

public static int helper(Node head, int val){
  if(head == null){
    return -1;
  }

  if(head.data == val){
    return 0; // consider the idx of head 0
  }
  int idx = helper(head.next, val);
  if(idx == -1){
    return -1;
  }
  return idx + 1;
}

public static int recursiveSearch( int val ){ // 0 base indexing
    return helper(head, val);
}

public static void main(String [] args){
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
     iterativeSearch(a, 14);

     System.out.println(recursiveSearch( 14));
  }
  }
