import java.util.ArrayList;

public class HashPath {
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
  
  //  dfs traversal
  public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){ //O(V+E)
    // step 1 - visit
    System.out.print(curr +" ");
    vis[curr] = true;
    // calling for neighour's
    for(int i=0;i<graph[curr].size();i++){
      Edge e = graph[curr].get(i);
      if(vis[e.dest] == false){ // checking for neighour
        dfs(graph,e.dest,vis);
      }
    }
  }

  // O(V+E)
  // similar to dfs
  public static boolean hasPath(ArrayList<Edge> [] graph, int src,int dest, boolean [] vis) {

      if(src == dest) {
        return true;
      }
      
      vis[src] = true;
      for(int i=0;i<graph[src].size();i++){
        Edge e = graph[src].get(i);
        // e.dest = neighbour
        if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)) {
            return true;
        }
      }
     return false;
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
    System.out.println(hasPath(graph, 0, 5, new boolean[v]));

  }
}
