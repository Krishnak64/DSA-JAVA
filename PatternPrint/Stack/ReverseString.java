import java.util.*;
public class ReverseString{
  public static String reverseString(String str){
    Stack<Character> s = new Stack<>();
    int idx = 0;
    while(idx < str.length()) {
      s.push(str.charAt(idx));
      idx++;
    }

    StringBuilder res = new StringBuilder("");
    while(s.size() > 0){
      res.append(s.pop());
    }
     return res.toString();
  }
  public static void main(String[] args) {
      String str = "abc";
      String result = reverseString(str);
      System.out.println(result);
  }
}