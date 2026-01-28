
import java.util.*;

public class FirstNonRepeatingLetter {
  
  public static void printNonRepeatigLetter(String str) {
    int [] freq = new int[26]; // to store frequency of each letter 
    Queue<Character> q = new LinkedList<>(); // to store the order of letters

    for(int i=0;i<str.length();i++) {
      char ch = str.charAt(i);
      q.add(ch); // add the character to the queue
      freq[ch - 'a']++; // increment the frequency of the character and ch - 'a' is used to convert character to index (0-25)
      
      while(!q.isEmpty()  && freq[q.peek() - 'a'] > 1) { // freq[q.peek() - 'a'] > 1 is determing  that  character is repeating
        q.remove(); // remove the character from the queue if its frequency is greater than 1
      }  

      if(q.isEmpty()) {
        System.out.print(-1+" ");// if the queue is empty, it means there is no non-repeating character
      }
      else {
        System.out.print(q.peek()+" "); // print the non-repeating character
      }
    }
    System.out.println();
  } 
  public static void main(String[] args) {
      String str = "aabccxb";
      printNonRepeatigLetter(str); // Output: a -1 b b b b x 
  }
}