import java.util.*;
public class PriorityQueueBasics {
   public static void main(String[] args) {
        PriorityQueue<Integer> p = new PriorityQueue<>(); //ascending order by default

        p.add(8); //log(n)
        p.add(0);
        p.add(2);
        p.add(4);
        p.add(29);

        while(!p.isEmpty()) {
            System.out.print(p.peek() +" "); //log(1)
            p.remove(); // log(n)
        }

        System.err.println();

        //Array.sort(Comparator.reverseOrder()); //descending order sorting array
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder()); //descending order me karne ke liye

        pq.add(8); //log(n)
        pq.add(0);
        pq.add(2);
        pq.add(4);
        pq.add(29);

        while(!pq.isEmpty()) {
            System.out.print(pq.peek() +" "); //log(1)
            pq.remove(); // log(n)
        }
   }
    
}
