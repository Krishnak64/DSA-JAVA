public class PalindromLinkedList{
  static class Node{
    char val;
    Node next;
    Node(char val){
      this.val = val;
      this.next = null;
    }
  }
  public static Node head;

  // reversing the linked list after the middle node
  public Node reverse(Node head){
        Node pre = null;
        Node curr = head;
        Node Next = null;
        while(curr!=null){
            Next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = Next;
        }
        return pre;
    }

     public boolean isPalindrome(Node head) {
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast.next.next!=null){  //use to find mid node
            slow = slow.next;
            fast = fast.next.next;
        }
        Node temp = reverse(slow.next);
        slow.next = temp;
        Node p1 = head;
        Node p2 = slow.next;
        while(p2!=null){
            if(p1.val!=p2.val) return false;
             p1 = p1.next;
             p2 = p2.next;
        }
        return true;
    }

  public static void main(String[] args) {
      Node a = new Node('A');
      Node b = new Node('B');
      Node c = new Node('C');
      Node d = new Node('B');
      Node e = new Node('A');
      a.next = b;
      b.next = c;
      c.next = d;
      d.next = e;
      e.next = null;
      head = a;
      
      
      System.out.println("Is the linked list a palindrome ? -->  " + new PalindromLinkedList().isPalindrome(head));
  }
}