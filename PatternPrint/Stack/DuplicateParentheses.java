import java.util.*;
public class DuplicateParentheses {
  public static boolean isDuplicate(String str){ // T.C--O(n), S.C--O(n)
    Stack<Character> s = new Stack<>();

    for(int i=0;i<str.length();i++){
      char ch = str.charAt(i);

      //chosing
      if(ch == ')') {
        int count = 0;
        while(s.pop() != '(') {
          
          count++;
        }
        if(count<1) {
           return true; // duplicate exist
        } 
      }
      else {
          //opening
          s.push(ch);
        }
    }
    return false;
  }
  
    public static void main(String[] args) {
    String str = "((a+b))"; // true
    System.out.println(isDuplicate(str));    
    }
}