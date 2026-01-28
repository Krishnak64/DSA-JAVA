import java.util.ArrayList;

public class ArrayListInmplementation{

  public static class Stack{

    static ArrayList<Integer> l = new ArrayList<>();

    public static boolean isEmpty(){
      if(l.size() == 0) return true;
      return false;
    }

    // push
    public static void push(int x){
      l.add(x);
    }
    //pop
    public static int pop(){
      if(isEmpty()){
        return -1;
      }
      int top = l.get(l.size()-1);
      l.remove(l.size() - 1);
      return top;
    }
    //peek
    public  static int peek(){
      if(isEmpty()){
        
        return -1;
      }
      int top = l.get(l.size() - 1);
      return top;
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