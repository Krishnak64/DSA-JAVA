import java.util.ArrayList;

public class ConnectComponents {
    public static class Edge{
    int src;
    int dest;
    //int wt; //if given
    // constructor
  public Edge(int s, int d){
    this.src = s;
    this.dest = d;
    
  }
  }
  public static void createGraph(ArrayList<Edge> graph[]){
    for(int i=0;i<graph.length;i++){ // it is use to create empty array list in each index of graph and avoid null
      graph[i] = new ArrayList<Edge>();
    }

     graph[0].add(new Edge(0, 1)); 
     graph[0].add(new Edge(0, 2));

    graph[1].add(new Edge(1,0));
    graph[1].add(new Edge(1,3));

    graph[2].add(new Edge(2, 0));
    graph[2].add(new Edge(2, 4));

    graph[3].add(new Edge(3, 1));
    graph[3].add(new Edge(3, 4));
    graph[3].add(new Edge(3, 5));

    graph[4].add(new Edge(3, 2));
    graph[4].add(new Edge(3, 3));
    graph[4].add(new Edge(3, 5));

    graph[5].add(new Edge(5, 3));
    graph[5].add(new Edge(5, 4));
    graph[5].add(new Edge(5, 6));

    graph[6].add(new Edge(6, 5));
  }

  public static void dfs(ArrayList<Edge> graph[]) {
    boolean vis[] = new boolean[graph.length];

    for(int i=0;i<graph.length;i++) { // for each component's of graph
        dfsUtil(graph, i, vis);
    }
  }
  
  //  dfs traversal
  public static void dfsUtil(ArrayList<Edge> graph[], int curr, boolean vis[]){ //O(V+E)
    // step 1 - visit
    System.out.print(curr +" ");
    vis[curr] = true;
    // calling for neighour's
    for(int i=0;i<graph[curr].size();i++){
      Edge e = graph[curr].get(i);
      if(vis[e.dest] == false){ // checking for neighour
        dfsUtil(graph,e.dest,vis);
      }
    }
  } 
  public static void main(String args[]){

     /*
         1 ---- 3
        /       |    \
       0        |     5 -- 6
       \        |   /
         2 ---- 4

         */

    int v =7;     
    ArrayList<Edge> graph[] = new ArrayList[v];
    createGraph(graph);
    dfs(graph);
    
  }
}
