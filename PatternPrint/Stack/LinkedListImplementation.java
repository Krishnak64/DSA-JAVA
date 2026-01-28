public class LinkedListImplementation{
  static class Node {
    int data;
    Node next;
    Node (int data){
      this.data = data;
      this.next = null;
    }
  }

  static class Stack {

    static Node head = null;

    public static boolean isEmpty(){
      if(head == null) return true;
      return false;
    }
    //push
    public static void push(int x){
      Node temp = new Node(x);
      if(isEmpty()){
        head = temp;
        return;
      }
      temp.next = head;
      head = temp;
    }
      
      //pop
      public static int pop(){
        if(isEmpty()){
        return -1;
      }
      int top = head.data;
      head = head.next;
      return top;
      }
      //peek
      public static int peek(){
          if(isEmpty()){
            return -1;
      }
      return head.data;
      }
  }
  
  public static void main(String[] args) {
      Stack s = new Stack();
      s.push(1);
      s.push(2);
      s.push(3);

      while(!s.isEmpty()){
        System.out.println(s.peek());
        s.pop();
      }
  }
}