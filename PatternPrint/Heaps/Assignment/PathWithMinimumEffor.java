import java.util.PriorityQueue;

public class PathWithMinimumEffor {
    static class Contains implements Comparable<Contains> {
         int min;
         int sum;

         public Contains(int sum,int min){
            this.sum = sum;
            this.min = min;
         }

         @Override
         public int compareTo(Contains c2){
            return this.min - c2.min;
         }
    }

    public static void main(String[] args) {
        int [][] arr = { { 31, 100, 65, 12, 18 },
                       { 10, 13, 47, 157, 6 },
                       { 100, 113, 174, 11, 33 },
                       { 88, 124, 41, 20, 140 },
                       { 99, 32, 111, 41, 20 } };


        PriorityQueue<Contains> pq = new PriorityQueue<>();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i][j+1] < arr[i][j]) {
                   pq.add(new PriorityQueue());
                }
            }
        }              
        

        }
    
}
