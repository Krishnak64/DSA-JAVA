import java.util.*;
public class KruskalsAlgorithm {

    public static class Edge implements Comparable<Edge>{
    int src;
    int dest;
    int wt; //if given
    // constructor
    public Edge(int s, int d, int wt){
        this.src = s;
        this.dest = d;
        this.wt = wt;
        
    }
    public int compareTo(Edge e2) {
       return this.wt - e2.wt; // ascending order
    }
  }

static void createGraph(ArrayList<Edge> edges) {
    //edge
    edges.add(new Edge(0, 1, 10));
    edges.add(new Edge(0, 2, 15));
    edges.add(new Edge(0, 3, 30));
    edges.add(new Edge(1, 1, 40));
    edges.add(new Edge(2, 1, 50));
}

    // disjoint set union

    static int n = 4; // vertics
    static int[] par = new int[n];
    static int [] rank = new int[n];

    public static void init() {
        for(int i=0;i<n;i++) {
            par[i] = i;
        }
    }

    public static int find(int x) {
        if(x == par[x]) {
            return x;
        }
 
        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB]) {
            par[parB] = parA;
        } else if(rank[parA] < rank[parB]) {
             par[parB] = parA;
        } else {
            par[parA] = parB;
        }
    }

     public static void kruskalMST(ArrayList<Edge> edges, int v) {
        init(); // parent of i ko i bnane ke liye
        Collections.sort(edges); // sorting the arraylist . O(ELOG(E))
        int mstCost = 0;
        int count = 0; // no of edges includes

        // O(V)
        for(int i=0;count < v-1;i++) { // we can also use i < edges.siz() but to avoid exptra operation we use count
            Edge e = edges.get(i);
         // (src, dest, wt)
            int parA = find(e.src); // src = a
            int parB = find(e.dest); // dest = b
            if(parA != parB) { // acyclic checking condition
                union(e.src, e.dest);
                mstCost += e.wt;
                count++;
            }

        }
        System.err.println(mstCost);
     }
    public static void main(String[] args) {
         int v = 4;
         ArrayList<Edge> edges = new ArrayList<>();
         createGraph(edges);
         kruskalMST(edges, v);
       }
}
