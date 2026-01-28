import java.util.Stack;
public class PushAtBottom{
  // 2nd Approach -- recursive
public static void pushAtButtom(Stack<Integer> s, int n){
    if(s.isEmpty()){
      s.push(n);
      return;
    }
    int top = s.pop();
    pushAtButtom(s,n);
    s.push(top);
}

  public static void main(String[] args){
    Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
       
       pushAtButtom(s,4);

    System.out.println("after push" + s);



    // Approach 1

    // Stack<Integer> r = new Stack<>();
    //   while(s.size()>0){
    //     r.push(s.pop());
    //   }
    //   s.push(4);
    //   while(r.size()>0){
    //     s.push(r.pop());
    //   }
    // System.out.println("after push 1 " + s);


  }
}