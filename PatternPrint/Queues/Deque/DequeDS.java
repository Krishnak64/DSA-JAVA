
import java.util.*;

public class DequeDS {
  public static void main(String[] args) {
      Deque<Integer> q = new LinkedList<>();
      q.addFirst(1);
      q.addFirst(4);
      q.addLast(3);
      q.addLast(9);
      System.out.println(q);
      System.out.println("First Element: " + q.getFirst());
      System.out.println("Last Element: " + q.getLast());
  }
}