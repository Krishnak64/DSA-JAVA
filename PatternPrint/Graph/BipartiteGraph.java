import java.util.ArrayList;
import java.util.*;

public class BipartiteGraph {
    public static class Edge{
    int src;
    int dest;
    
  public Edge(int s, int d){
    this.src = s;
    this.dest = d;
    
    
  }
  }
  public static void createGraph(ArrayList<Edge> graph[]){
    for(int i=0;i<graph.length;i++){ // it is use to create empty array list in each index of graph and avoid null
      graph[i] = new ArrayList<Edge>(); // converting into empty arraylist
    }

    //0 vertex
     graph[0].add(new Edge(0, 1)); 
     graph[0].add(new Edge(0, 2));

    graph[1].add(new Edge(1,0));
    graph[1].add(new Edge(1,3));

    graph[2].add(new Edge(2, 0));
    graph[2].add(new Edge(2, 4));

    graph[3].add(new Edge(3, 1));
    graph[3].add(new Edge(3, 4));

    graph[4].add(new Edge(4, 2));
    graph[4].add(new Edge(4, 3));

}

public static boolean isBipartite(ArrayList<Edge> [] graph) { // O(V+E)
    int [] col = new int[graph.length];
    for(int i=0;i<col.length;i++) {
        // putting -1 to all the col array idx
        col[i] = -1; // no color
    }

    Queue<Integer> q = new LinkedList<>();

    for(int i=0;i<graph.length;i++) {
        if(col[i] == -1) { // BFS
            q.add(i);
            col[i] = 0; // yellow
            while(!q.isEmpty()) {
                int curr = q.remove();
                for(int j=0;j<graph.length;j++) { // for neighbour's finding 
                    Edge e = graph[curr].get(j); // e.dest
                    if(col[e.dest] == -1) {
                        int nextCol = col[curr] == 0 ? 1 : 0;
                        col[e.dest] = nextCol;
                        q.add(e.dest); // adding neighbour's
                    }
                    else if(col[e.dest] == col[curr]) { // when curr and next neighbour's color is same
                        return false; // NOT bipartite
                    }
                }
            }

        }
    }
    return true;
}
 
  public static void main(String args[]){
    // 
     /*
              0 --------- 2
             /            /
            /            /
           1            4
            \          /
             \        /
              \      /
               \    /
                 3  

              FALSE   

         */
       
    int v =5;     
    ArrayList<Edge> graph[] = new ArrayList[v]; // initially contains null in each idx
    createGraph(graph);


  }
}
