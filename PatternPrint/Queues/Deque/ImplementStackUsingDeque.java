import java.util.*;
public class ImplementStackUsingDeque {
  static class Stack {
    Deque<Integer> q = new LinkedList<>();

    public void push(int data) {
      q.addLast(data);
    }

    public int remove() {
      if(q.isEmpty()) {
        System.out.println("Stack is Empty");
        return -1;
      }
  
      return q.removeLast();
    }

    public int peek() {
      if(q.isEmpty()) {
        System.out.println("Stack is Empty");
        return -1;
      }
  
      return q.getLast();
    }
  }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(4);
        s.push(2);

        System.out.println("peek --> " + s.peek());

    }
}