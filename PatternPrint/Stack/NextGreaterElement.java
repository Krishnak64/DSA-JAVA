
import java.util.Stack;

public class NextGreaterElement{

  public static void print(int[] arr){
    for(int i= 0; i < arr.length;i++){
      System.out.println(arr[i]);
  }   
  }
  public static void main(String[] args) {
      int [] arr = {6,8,0,1,3};
      Stack<Integer>  s = new Stack<>();
      int [] nxtGreater = new int[arr.length];

      // T.C: O(n) not O(n*n) as each element is pushed and popped from the stack at most once
      for(int i = arr.length - 1;i>=0;i--){
          // step 1: pop elements from stack until we find a greater element
          while(!s.isEmpty() && arr[s.peek()] <= arr[i]){ //we are actually storing idx into stacks
              s.pop();
          }
          //step 2
          if(s.isEmpty()){
              nxtGreater[i] = -1; //if stack is empty, no greater element found
      }
          else{
              nxtGreater[i] = arr[s.peek()]; //peek gives us the index of the next greater element
          }
          //step 3: push current index onto stack
          s.push(i);
      }

      //print the next greater element array
      for(int i=0;i<nxtGreater.length;i++){
          System.out.print(nxtGreater[i] + " ");
      }

      // next greater right
      // next greater left
      //next smaller right
      //next smaller left
  }
}