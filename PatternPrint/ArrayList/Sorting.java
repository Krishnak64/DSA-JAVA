
import java.util.ArrayList;
import java.util.Collections;

public class Sorting{
  public static void main(String[] args) {
      ArrayList<Integer> l = new ArrayList<>();
      l.add(6);
      l.add(2);
      l.add(0);
      l.add(8);
      l.add(1);

      System.out.println(l);
      //ascending order
      Collections.sort(l);
      System.out.println("ascending order :-> "+l);

      //descending order
      Collections.sort(l, Collections.reverseOrder());
      System.out.println("descending order :-> "+l);
  }
}