import java.util.*;
public class InterLeavingTwoHalfOfaQueue {
  //1st approach by me
  public static void interLeavingTwoHalfOfaQueue(Queue<Integer> q) {
     Stack<Integer> s = new Stack<>();
      int halfSize = q.size() / 2;
      for(int i=1;i<=halfSize;i++) {
        s.push(q.remove()); // contains reverse elements of first half
      }
      
      Stack<Integer> st = new Stack<>();  
      while(s.size() > 0) { // use for correct order
        st.push(s.pop());
      }
      while(!st.isEmpty()) {
        q.add(st.pop()); // adding last in queue
        q.add(q.remove()); // adding first element to the end
      }
      System.out.println("Interleaved Queue: " + q);
  }

  //2nd approach
  public static void interLeavingTwoHalfOfaQueue2( Queue<Integer> q1) {
      int halfSize = q1.size() / 2;
      Queue<Integer> q2 = new LinkedList<>();
      for(int i=0;i<halfSize;i++) {
          q2.add(q1.remove()); // first half of the queue
      }
      while(!q2.isEmpty()) {
          q1.add(q2.remove()); 
          q1.add(q1.remove()); // interleaving
      }
      System.out.println("Interleaved Queue: " + q1);
  }
  public static void main(String[] args) {
      Queue<Integer> q = new LinkedList<>();
      q.add(1);
      q.add(2);
      q.add(3);
      q.add(4);
      q.add(5);
      q.add(6);
      q.add(7);
      q.add(8);

      interLeavingTwoHalfOfaQueue(q);
      // Output: Interleaved Queue: [1, 5, 2, 6, 3, 7, 4, 8]
      Queue<Integer> q1 = new LinkedList<>();
      q1.add(1);
      q1.add(2);
      q1.add(3);
      q1.add(4);
      q1.add(5);
      q1.add(6);
      q1.add(7);
      q1.add(8);
      
      interLeavingTwoHalfOfaQueue2(q1); 
      
      // Output: Interleaved Queue: [1, 5, 2, 6, 3, 7, 4, 8]
     
  }
}