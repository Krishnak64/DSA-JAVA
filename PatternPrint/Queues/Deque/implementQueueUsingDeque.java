
import java.util.*;

public class implementQueueUsingDeque{
  public static class Queue {
    Deque<Integer> q = new LinkedList<>();

    public void add(int data) {
        q.addLast(data);
    }

    public int remove() {
      return q.removeFirst();
    }

    public int peek() {
      return q.getFirst();
    }
  }
   public static void main(String[] args) {
        Queue s = new Queue();
        s.add(1);
        s.add(4);
        s.add(2);

        System.out.println("peek " + s.peek());
   }
}