import java.util.PriorityQueue;

public class NearbyCars {

    public static class Point implements Comparable<Point>{
        int x; // x axis point
        int y; // y axis point
        int distSqr; // distance from origin
        int idx;

        public Point(int x, int y, int distSqr, int idx){
            this.x = x;
            this.y = y;
            this.distSqr = distSqr;
            this.idx = idx;
        }

        @Override
        public int compareTo(Point p2){ // comparing on the basis of distSqr
            return this.distSqr - p2.distSqr; // sorting in ascending order
        }
    }
    public static void main(String[] args) {
        int [][] pts = {{3, 3}, {5, -1}, {-2, 4}}; //coordinates points
        int k = 2; // no of nearby car

        PriorityQueue<Point> pq = new PriorityQueue<>();
        for(int i=0;i<pts.length;i++){
            int distSqr = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1]; // x*x + y*y
            pq.add(new Point(pts[i][0], pts[i][1],distSqr,i));
        }
        // printing nearest k car's only
        for(int i=0;i<k;i++){
            System.out.println("C"+pq.remove().idx); //printing idx of earest car
        }  
    }
}
