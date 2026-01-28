import java.util.*;
public class QueueUsingTwoStacks {
  // this is a simple implementation of a queue using two stacks
  public static class Queue {
    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>(); //helper

    // O(1)
    public static boolean isEmpty() {
       return s1.isEmpty();
    }

    //add -- O(n)
    public static void add(int x) {
      while(!s1.isEmpty()) {
        s2.push(s1.pop());
      }

      s1.push(x);
      while(!s2.isEmpty()) {
        s1.push(s2.pop());
      }
    }

    //remove -- O(1)
    public static int remove() {
      if(s1.isEmpty()) {
        System.out.println("Empty stack ");
        return -1;
      }

      int del = s1.pop();
      return del;
    }

    //peek -- O(1)
    public static int peek() {
        if(s1.isEmpty()) {
        System.out.println("Empty stack ");
        return -1;
      }
      return s1.peek();
    }

  }
  public static void main(String[] args) {
      Queue q = new Queue();
      q.add(1);
      q.add(2);
      q.add(3);

      while(!q.isEmpty()) {
        System.out.println(q.peek());
        q.remove();
      }
  }
}