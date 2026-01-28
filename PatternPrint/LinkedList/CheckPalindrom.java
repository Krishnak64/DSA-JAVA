import java.util.ArrayList;

public class CheckPalindrom{

   public static class Node{
      int data;
      Node next;
      Node(int data){
        this.data = data;
      }
  }
  public static Node head;
  public static Node tail;

// 1'st Approach
 public static Node findMid(Node head){
    Node slow = head;
    Node fast = head;

    while(fast != null && fast.next !=null){
      slow = slow.next; // Move slow by 1
      fast = fast.next.next; // Move fast by 2
    }
    return slow; // Slow will be at the middle node
 }
public static boolean isPalindrom(){ // T.C --> O(n), S.C --> O(1)
  if(head == null || head.next == null){
    return true; // Empty list or single node is a palindrome
  }
  //step1 - Find the middle of the linked list using slow and fast pointers
  Node midNode = findMid(head);

  //step2 -- Reverse the second half of the linked list
  Node prev = null;
  Node curr = midNode;
  Node next;
  while(curr != null){
    next = curr.next; //Store next node
    curr.next = prev;
    prev = curr; //Move prev to current
    curr = next; //Move current to next
  }

  Node right = prev; // right half head
  Node left = head;

  //step3 -- Compare the first half and the reversed second half
  while(right != null){
    if(left.data != right.data){
      return false;
    }
    left = left.next; // Move to next node in the first half
    right = right.next; // Move to next node in the reversed second half
  }
  return true; // If all nodes matched, it's a palindrome
}


// 2nd Approach --> using ArrayList
public static boolean palindrom(Node head, Node tail){
   ArrayList<Integer> li = new ArrayList<>();
   int size = 0;
   Node temp = head;
   while(temp != null){ // use to find size
      size++;
      temp = temp.next;
   }
   temp = head;
   for(int i=0;i<size;i++){
    li.add(temp.data);
    temp = temp.next;
   }

   int lp =0 ; // two ponter approach
   int rp = li.size()-1;
   while(lp < rp){
    if(li.get(lp) != li.get(rp)){
      return false;
    } else {
       lp++;
       rp--;
    }
   }
   return true;
}
  public static void main(String[] args) {
     Node a = new Node(1);
     Node b = new Node(2);
     Node c = new Node(3);
     Node d = new Node(3);
     Node e = new Node(1);
     a.next = b;
     b.next = c;
     c.next = d;
     d.next = e;
     e.next = null;
     head = a;
     tail = e;
     //System.out.println("Is the linked list a palindrome? " + isPalindrom());
     System.out.println(palindrom(head, tail));
  }
}