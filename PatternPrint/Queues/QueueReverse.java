import  java.util.*;
public class QueueReverse {

  public static Queue<Integer> reverseQueue(Queue<Integer> q) { // T.C -- O(n)
     
    Stack<Integer> s = new Stack<>();
    if(q.isEmpty()) {
      System.out.println("Queue is Empty ");
      return q;
    }
    int n = q.size();
    while(!q.isEmpty()) {
      s.push(q.remove());
          }
    while(!s.isEmpty()) {
      q.add(s.pop());
    }
          
    return q;
  }
  public static void main(String[] args) {
    Queue<Integer> q = new LinkedList<>();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    
    System.out.println("Original Queue: " + q);
    
    reverseQueue(q);
    
    System.out.println("Reversed Queue: " + q);
  }
}