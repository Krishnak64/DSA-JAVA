public class CirrcularQueueUsingArray{

  public static class Queue {
    static int arr[];
    static int size ;
    static int rear ;
    static int front;


    Queue(int n) {
      arr = new int[n];
      rear = -1;
      size = n;
      rear = -1;
      front = -1; // Initialize front to -1 for circular queue
    }

    public static boolean isEmpty() {
      return rear == -1 && front == -1;
    }

    public static boolean isFull() {
       return (rear + 1) % size == front;
    }

    //add
    public static void add(int x) {
      if(isFull()) {
        System.out.println("Queue is full");
        return;
      } 
       // add 1st element
       if(front == -1) {
        front = 0;
       }
        rear = (rear + 1) % size; // if starting array  is empty and rest is full
        arr[rear] = x;
      
    }

    //remove
    public static int remove() {
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
    
      int result = arr[front];
      // last element
      if(front == rear) {
        rear = front = -1;
      }
      else {
        front = (front + 1) % size;  
        return result;
      }
     return result;
    }

    //peak
    public static int peek(){
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
      
      return arr[front];
    }
  }
  public static void main(String[] args) {
      Queue q = new Queue(3);
      q.add(3);
      q.add(5);
      q.add(7);
      System.out.println(q.remove());
      q.add(8);
      System.out.println(q.remove());

      while(!q.isEmpty()) {
        System.out.println(q.peek());
        q.remove();
      }

  }
}