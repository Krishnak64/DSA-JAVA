
import java.util.*;

public class ReverseTheFirstKelementOfAQueue {
  //done by me
  public static Queue<Integer> reverseFirstGivenEle(Queue<Integer> q , int k) {
    Stack<Integer> s = new Stack<>();
    Queue<Integer> q1 = new LinkedList<>();
    for(int i=1;i<=k;i++) {
      s.push(q.remove());
    }
    while(!s.isEmpty()){
      q1.add(s.pop());
    }
    while(!q.isEmpty()) {
      q1.add(q.remove());
    }

    while(!q1.isEmpty()) {
      q.add(q1.remove());
    }

    return q;
  }
  public static void main(String[] args) {
      Queue<Integer> q = new LinkedList<>();
      q.add(10);
      q.add(20);
      q.add(30);
      q.add(40);
      q.add(50);
      q.add(60);
      q.add(70);
      q.add(80);
      q.add(90);
      q.add(100);

      int k = 5;

      reverseFirstGivenEle(q,k);

      System.out.println(q);

  }
}