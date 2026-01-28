import java.util.*;
class TopologicalSortUsing_Kahns{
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
      graph[i] = new ArrayList<Edge>();
    }

    graph[2].add(new Edge(2, 3)); 

    graph[3].add(new Edge(3,1));

    graph[4].add(new Edge(4, 0));
    graph[4].add(new Edge(4, 1));

    graph[5].add(new Edge(5,0));
    graph[5].add(new Edge(5, 2));
  }

  // calculating indegree
 public static void calIndeg(ArrayList<Edge> graph[], int indeg[]) {
  for(int i=0;i<graph.length;i++) {
    int v = i;
    for(int j=0;j<graph[v].size();j++) {
      Edge e = graph[v].get(j);
      indeg[e.dest]++;
    }
  }
 }

 public static void topSort(ArrayList<Edge> graph[]) {
  int [] indeg = new int[graph.length];
  calIndeg(graph, indeg);
  Queue<Integer> q = new LinkedList<>();
  
  for(int i=0;i<indeg.length; i++) {
    if(indeg[i] == 0) {
      q.add(i);
    }
  }

  //bfs
  while(!q.isEmpty()) {
    int curr = q.remove();
    System.err.print(curr +" ");

    for(int i=0;i<graph[curr].size();i++) {
         Edge e = graph[curr].get(i);
         indeg[e.dest]--;
         if(indeg[e.dest] == 0) {
          q.add(e.dest);
         }
    }
  }

  System.err.println();
 }
   
  public static void main(String[] args){
   int v = 6;
   ArrayList<Edge> graph[] = new ArrayList[v];
   createGraph(graph);

   topSort(graph);
   }
}