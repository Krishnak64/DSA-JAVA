import java.util.*;
public class KosarajusAlgorithm_SCC{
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

    graph[0].add(new Edge(0, 2)); 
    graph[0].add(new Edge(0, 3)); 

    graph[1].add(new Edge(1,0));

    graph[2].add(new Edge(2, 1));
    
    graph[3].add(new Edge(3, 4));
  }

  public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){ //O(V+E)
   
    System.out.print(curr +" ");
    vis[curr] = true;
    
    for(int i=0;i<graph[curr].size();i++){
      Edge e = graph[curr].get(i);
      if(vis[e.dest] == false){ 
        dfs(graph,e.dest,vis);
      }
    }
  }

 public static void topSort(ArrayList<Edge> graph[] , int curr, boolean vis[], Stack<Integer> stack){
    //performing dfs
    vis[curr] = true;

    for(int i=0;i<graph[curr].size();i++){
      Edge e = graph[curr].get(i);

      if(!vis[e.dest]){
        topSort(graph, e.dest, vis, stack);
      }
    }

    stack.push(curr); // push the current node to stack after all its neighbours are visited

  }
public static void kosaraju(ArrayList<Edge> graph[], int v) {
  //step 1 -> topological Sort
  Stack<Integer> s = new Stack<>();
  boolean [] vis = new boolean[v];

  for(int i=0;i<v;i++) {
    if(!vis[i]) {
      topSort(graph, i, vis, s);
    }
  }

  //step2 -> Transpose
  // creating transpose graph
  ArrayList<Edge> transpose[] = new ArrayList[v];
  for(int i=0;i<graph.length;i++) {
    vis[i] = false; // again mark as false because it becomes true 
    transpose[i] = new ArrayList<Edge>();
  }

  for(int i=0;i<v;i++) {
    for(int j=0;j<graph[i].size();j++) {
      Edge e = graph[i].get(j); // e.src -> e.dest
      transpose[e.dest].add(new Edge(e.dest,e.src)); // adding  reverse(e.dest -> src) element of graph in transpose
    }
  }

  // step 3 -> takeout one by one element from stack and call dfs for transpose graph

  while(!s.isEmpty()) {
    int curr = s.pop();
    if(!vis[curr]) {
      System.out.print("SCC -> ");
      dfs(transpose, curr, vis); //scc
      System.out.println();
    }
  }
}
   
  public static void main(String[] args){
   int v = 5;
   ArrayList<Edge> graph[] = new ArrayList[v];
   createGraph(graph);

   kosaraju(graph, v);
   }
}
   

