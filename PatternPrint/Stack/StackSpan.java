import java.util.*;
public class StackSpan{
  public static void stockSpan(int[] stocks, int[] span){
    Stack<Integer> s = new Stack<>();
    span[0] = 1; // The span for the first stock is always 1
    s.push(0); // Push the index of the first stock onto the stack

    for(int i = 1;i<stocks.length;i++){
      int currPrice = stocks[i];
      // Pop elements from the stack while the current price is greater than or equal to the price at the index on top of the stack;
      while(!s.isEmpty() && stocks[s.peek()] < currPrice){
        s.pop();
      }
      if(s.isEmpty()){
        span[i] = i + 1; // If the stack is empty, it means all previous prices were less than the current price
      } else {
        int prevHigh = s.peek(); // Get the index of the last price that was greater than the current price
        span[i] = i - prevHigh; // The span is the difference between the current index and the index on top of the stack
      }
      s.push(i); // Push the current index onto the stack
    }
  }
  public static void main(String[] args) {
      int[] stocks = {100, 80, 60, 70, 60,  85,100};
      int [] span = new int[stocks.length];
      stockSpan(stocks, span);

      for(int i=0;i<span.length;i++){
          System.out.println(span[i] + " ");
      }
  }
}