import java.util.*;
public class GenerateBinaryNo {
  public static void main(String[] args) { // T.C --> O(n) , S.C --> O(log(n))
    
    int n = 5;
    if (n <= 0) {
      System.out.println("Please enter a positive integer.");
      return;
    }
    
    System.out.println("First " + n + " Binary Numbers are: ");
    Queue<String> q = new LinkedList<>();
    q.add("1"); // Start with the first binary number
    for (int i = 0; i < n; i++) {
      String current = q.remove();
      System.out.print(current + " ");
      // Generate the next binary numbers by appending '0' and '1'
      q.add(current + "0");
      q.add(current + "1");
    }
   }
}