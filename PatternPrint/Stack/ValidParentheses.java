import java.util.Stack;
public class ValidParentheses{
  public static boolean isValid(String s){
    Stack<Character> k = new Stack<>();
    for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            // pushing onto stack
            if(ch == '(' || ch == '[' || ch =='{') {
                k.push(ch);
            }
           
            else {
                 // if no element is in stack --- "})] " this case
                if(k.isEmpty()) {
                    return false;
                }
            
            //checking parentheses
            if((k.peek() == '(' && ch == ')')  ||  
               (k.peek() == '[' && ch == ']')  || 
               (k.peek() == '{' && ch == '}') ) {

                 k.pop();
            } else {
                   return false;
            }
            }
        }
        if(k.isEmpty()) {
            return true;
        }
        return false;
  }
  public static void main(String [] args){ //T.C: O(n) S.C: O(n)
    String s = "(){}[]";
    System.out.println("Is this string valid  ? " + isValid(s));
  }
}