public class ArrayImplementation{

  public static class Queue {
    
    static int arr[];
    static int size ;
    static int rear ;


    Queue(int n) {
      arr = new int[n];
      rear = -1;
      size = n;
      rear = -1;
    }

    public static boolean isEmpty() {
      return rear == -1;
    }

    //add
    public static void add(int x) {
      if(rear == size - 1) {
        System.out.println("Queue is full");
        return;
      } else {
        rear++;
        arr[rear] = x;
      }
    }

    //remove
    public static int remove() {
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
        int front = arr[0];

        for(int i=0;i<rear;i++){  // shifting the arr elements by one and not moving front 
          arr[i] = arr[i+1];
        }
        rear = rear - 1;
      return front;
    }

    //peak
    public static int peek(){
      if(isEmpty()){
        System.out.println("empty queue");
        return -1;
      } 
      
      return arr[0];
    }
  }
  public static void main(String[] args) {
      Queue q = new Queue(4);
      q.add(3);
      q.add(5);
      q.add(7);

      while(!q.isEmpty()) {
        System.out.println(q.peek());
        q.remove();
      }

  }
}