import java.util.ArrayList;

public class BellmanFord {
    public static class Edge{
    int src;
    int dest;
    int wt; //if given
    // constructor
  public Edge(int s, int d, int wt){
    this.src = s;
    this.dest = d;
    this.wt = wt;
    
  }
  }
  public static void createGraph(ArrayList<Edge> graph[]){
    for(int i=0;i<graph.length;i++){ // initially it contain null than it is use to create empty array list in each index of graph 
      graph[i] = new ArrayList<Edge>(); // converting into empty arraylist
    }

    //0 vertex
     graph[0].add(new Edge(0, 1, 2)); 
     graph[0].add(new Edge(0, 2, 4));

    graph[1].add(new Edge(1,2, -4));
    

    graph[2].add(new Edge(2, 3,2));

    graph[3].add(new Edge(3, 4, 4));


    graph[4].add(new Edge(4, 1, -1));

    
  }

  public static void createGraph2(ArrayList<Edge> graph){
    
    //0 vertex
     graph.add(new Edge(0, 1, 2)); 
     graph.add(new Edge(0, 2, 4));

    graph.add(new Edge(1,2, -4));
    

    graph.add(new Edge(2, 3,2));

    graph.add(new Edge(3, 4, 4));


    graph.add(new Edge(4, 1, -1));
  }
 
  //approch 1
 public static void bellman(ArrayList<Edge> graph[], int src) {
    int [] dist = new int[graph.length];
    for(int i=0;i<dist.length;i++) { // puting infinity
        if(i!=src) {
            dist[i] = Integer.MAX_VALUE;
        }
    }

    int V = graph.length;
    //algo -- O(V*E)
    for(int i=0 ;i<V-1;i++) {
        //edges - O(E)
        for(int j=0;j<graph.length;j++) { // vertices
            for(int k=0;k<graph[j].size();k++) { // edge for each vertices
                 Edge e = graph[j].get(k);
                 // u, v, wt
                 int  u = e.src;
                 int v = e.dest;
                 int wt = e.wt;
 
                 // relaxation
                 if( dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) { // updating distance of src to v
                    dist[v] = dist[u] + wt;
                 }

            }
        }
    }

    // print
    for(int i=0;i<dist.length;i++) {
        System.err.print(dist[i]+" ");
    }
    System.err.println();
 }

 //approach 2
 public static void bellman2(ArrayList<Edge> graph, int src, int v) {
    int [] dist = new int[v];
    for(int i=0;i<dist.length;i++) {
        if(i!=src) {
            dist[i] = Integer.MAX_VALUE;
        }
    }

    //algo -- O(V*E)
    for(int i=0 ;i<v-1;i++) {
        //edges - O(E)
        for(int j=0;j<graph.size();j++) { // vertices
                 Edge e = graph.get(j);
                 // u, v, wt
                 int  u = e.src;
                 int V = e.dest;
                 int wt = e.wt;
 
                 // relaxation
                 if( dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[V]) { // updating distance of src to v
                    dist[V] = dist[u] + wt;
                 }
            }
    }

    // print
    for(int i=0;i<dist.length;i++) {
        System.err.print(dist[i]+" ");
    }
    System.err.println();
 }
  public static void main(String args[]){

    int v =5;     
    //ArrayList<Edge> graph[] = new ArrayList[v]; // initially contains null in each idx
    ArrayList<Edge> edge = new ArrayList<>();
    //createGraph(graph);
    createGraph2(edge);

 
   // bellman(graph, 0);
   bellman2(edge, 0, v);
  }
}
  