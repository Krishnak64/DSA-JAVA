import java.util.PriorityQueue;
public class PriorityQueueForObject {
    public static class Student implements Comparable<Student>{ // classes ke under priority define karne ke liye hum implement karte ha Comparable<> interface, (Comparable<> interface classes ke object ko compare karne ki power provide karta hai )
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) { // it is a function from Comprable interface and we are overriding 
            return this.rank - s2.rank; // comparing on the bases of rank in ascending order
        } 
    }
    public static void main(String [] args){
        PriorityQueue<Student> p = new PriorityQueue<>(); // we have to perform all the above steps to pass the Object inside the priorityQueue

        p.add(new Student("A", 4)); //log(n)
        p.add(new Student("B", 5));
        p.add(new Student("C", 2));
        p.add(new Student("D", 12));

        while(!p.isEmpty()) {
            System.out.println(p.peek().name +" -> " +p.peek().rank); //log(1)
            p.remove(); // log(n)
        }
    }
}
