
import java.util.*;
public class GenerateBinaryNumbers {
   public static void main(String[] args) {
      Queue<String> q = new LinkedList<>();
      int n = 5;// Number of binary numbers to generate
      q.add("1"); // Start with the first binary number
      System.out.println("First " + n + " Binary Numbers are: ");
      for(int i=0;i<n;i++) {
         String s1 = q.peek();
         q.remove();
         System.out.println(s1);
         String s2 = s1;
         q.add(s1 + "0");
         q.add(s2 + "1");
      }
 }
}