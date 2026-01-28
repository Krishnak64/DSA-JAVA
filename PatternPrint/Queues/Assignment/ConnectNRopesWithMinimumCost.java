
import java.util.PriorityQueue;

public class ConnectNRopesWithMinimumCost {
public static int minCost(int [] arr, int n) {
   PriorityQueue<Integer> pq = new PriorityQueue<>();// Min Heap --> by default remove minimum element from priority queue
    for(int i=0;i<n;i++) {
      pq.add(arr[i]);
    }
    
    int res = 0;
    while(pq.size()>1) {
      int first = pq.poll(); // remove first min element
      int second = pq.poll(); // remove second min element
      // add the cost of connecting two ropes
  
      res += first + second;

      pq.add(first + second);
    }
    return res;
}
  public static void main(String[] args) {
      int [] arr ={4,3,2,6};
      int size = arr.length;
      System.out.println(minCost(arr, size));
  }
}