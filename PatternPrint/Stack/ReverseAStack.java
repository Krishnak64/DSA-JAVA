import java.util.Stack;

public class ReverseAStack{

  public static void pushAtButtom(Stack<Integer> s, int n){
    if(s.isEmpty()){
      s.push(n);
      return;
    }
    int top = s.pop();
    pushAtButtom(s,n);
    s.push(top);
  }
public static void reverseStack(Stack<Integer> s){
  if(s.isEmpty()){
    return;
  }
  int top = s.pop();
  reverseStack(s);
  pushAtButtom(s, top);
}
public static void printStack(Stack<Integer> s){
  while(s.size() > 0){
    System.out.println(s.pop() + " ");
  }
}
  public static void main(String [] args){
    Stack<Integer> s = new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
    
    
    reverseStack(s);
    
    printStack(s);
  }
}