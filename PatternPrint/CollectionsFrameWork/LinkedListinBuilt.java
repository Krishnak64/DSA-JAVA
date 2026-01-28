import java.util.LinkedList;
// LinkedList is a part of Java's Collection Framework and provides a way to store elements in a linear order.
// It is similar to ArrayList but allows for more efficient insertions and deletions at both ends of the list.
public class LinkedListinBuilt{
  public static void main(String [] args){
  LinkedList<Integer> ll = new LinkedList<>();
   // add
  ll.addLast(1);
  ll.addLast(2);
  ll.addFirst(0);

  System.out.println("LinkedList after adding elements: " + ll);
  // remove
  ll.removeFirst();
  }
}