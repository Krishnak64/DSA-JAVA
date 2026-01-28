import java.util.*;
public class StackUsingTwoQueue {
  // this is a simple implementation of a stack using two queues
  static class Stack {
    static Queue<Integer> q1 = new LinkedList<>();
    static Queue<Integer> q2 =  new LinkedList<>();
    // we are using two queues simultaneously to implement stack

    public static boolean isEmpty() {
      return q1.isEmpty() && q2.isEmpty();
    }

    // add -- O(1)
    public static void push(int x) {
      if(!q1.isEmpty()) {
        q1.add(x);
      } else {
        q2.add(x);
      }
    }

    //pop -- O(n)
    public static int pop() {
      if(isEmpty()) {
        System.out.println("Stack is empty");
        return -1;
      }
      int top = -1;

      // case 1 --> if q1 is not empty, we will pop from q1
      if(!q1.isEmpty()) {
        while(!q1.isEmpty()) {
          top = q1.remove();
          if(q1.isEmpty()) {
            break;
          }
          q2.add(top);
        }
      }
      else { // case 2 --> if q2 is not empty, we will pop from q2
         while(!q2.isEmpty()) {
          top = q2.remove();
          if(q2.isEmpty()) {
            break;
          }
          q1.add(top);
        }
      }
      return top;
    }
    // peek -- O(n)
    public static int peek() {
      if(isEmpty()) {
        System.out.println("Stack is empty");
        return -1;
      }
      int top = -1;

      // case 1 --> if q1 is not empty, we will pop from q1
      if(!q1.isEmpty()) {
        while(!q1.isEmpty()) {
          top = q1.remove();
          
          q2.add(top);
        }
      }
      else { // case 2 --> if q2 is not empty, we will pop from q2
         while(!q2.isEmpty()) {
          top = q2.remove();
          
          q1.add(top);
        }
      }
      return top;
    }

  }
  public static void main(String[] args) {
      Stack s = new Stack();
      s.push(1);
      s.push(2);
      s.push(3);

      while(!s.isEmpty()) {
        System.out.println(s.peek());
        s.pop();
      }
  }
}