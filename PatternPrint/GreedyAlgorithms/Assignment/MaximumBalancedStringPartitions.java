import java.util.*;
public class MaximumBalancedStringPartitions {
  // checking that string contains equal no of L and R or not

  // Maam
  public static int equalNo(String str ){
    int n = str.length();
    if(n == 0) {
      return 0;
    }

    int r = 0, l = 0;
    int ans = 0;
    for(int i=0;i<n;i++) {
       char ch = str.charAt(i);
       if(ch == 'L' ) {
        l++;
       } else {
        r++;
       }
       if(r==l) {
       ans++;
       }
    }
    return ans;
  }
  public static void main(String [] args) {
    String str = "LRRRRLLRLLRL";

    // myself
    int count = 0;
    Stack<Character> s = new Stack<>();

    int countL = 0;
    for(int i=0; i<str.length(); i++) {
      char ch = str.charAt(i);
      if(ch == 'L' || ch == 'R') {
        if(ch == 'R') {
          s.push(ch);
        } else if(ch == 'L' && countL < 1) {
          s.push(ch);
          countL++;
        } else if(ch == 'L') {
           s.push(ch);
           while(!s.isEmpty()) {
            s.pop();
           }
           count++;
           countL = 0;
        }
      }
    }
    System.out.println(count);
  }
}