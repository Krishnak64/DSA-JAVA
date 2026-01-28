import java.util.ArrayList;

public class CycleDetection_DirectedGraph {
    // Cycle Detection in directed graph using DFS
  public static class Edge{
    int src;
    int dest;
  public Edge(int s, int d){
    this.src = s;
    this.dest = d;
  }
  }
  public static void createGraph(ArrayList<Edge> graph[]){ // TRUE - cycle

    for(int i=0;i<graph.length;i++){ // it is use to create empty array list in each index of graph and avoid null
      graph[i] = new ArrayList<Edge>();
    }

    graph[0].add(new Edge(0, 2)); 
    graph[1].add(new Edge(1,0));
    graph[2].add(new Edge(2, 3));
    graph[3].add(new Edge(3, 0));
  } 

  // function use to traverse all the component of graph
  public static boolean isCycle(ArrayList<Edge> graph[] ){

   boolean vis[] = new boolean[graph.length];
   boolean stack[] = new boolean[graph.length];

   for(int i=0;i<graph.length;i++) {
    if(!vis[i]) {
        if(isCyclicUtil(graph, vis, i, stack)) {
            return true;
        }
    }
   }
   return false;
  }

  // just like DFS
  // main work
  public static boolean isCyclicUtil(ArrayList<Edge> graph[] ,boolean vis[] ,int curr, boolean stack[]){
    vis[curr] = true;
    stack[curr] = true;

    for(int i=0;i<graph[curr].size();i++){
      Edge e = graph[curr].get(i);
      if(stack[e.dest]==true) {  //cyclic condition
        return true;
      } else if(vis[e.dest]==false){
            if(isCyclicUtil(graph,vis, e.dest, stack)){
            return true;
            }
      }
    }

    stack[curr] = false;
    return false;
  }
  public static void main(String[] args){
   int v = 4;
   ArrayList<Edge> graph[] = new ArrayList[v];
   createGraph(graph);

   System.err.println(isCycle(graph));
   }
}
