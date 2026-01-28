package Assignment;
import java.util.ArrayList;
import java.util.*;

public class CycleDetection_UndirectedBFS {
    public static class Edge{
    int src;
    int dest;
  public Edge(int s, int d){
    this.src = s;
    this.dest = d;
  }
  }
  public static void createGraph(ArrayList<Edge> graph[]){
    for(int i=0;i<graph.length;i++){
      graph[i] = new ArrayList<Edge>();
    }
    graph[0].add(new Edge(0,1));
    graph[0].add(new Edge(0,2));
    graph[0].add(new Edge(0,3));

    graph[1].add(new Edge(1,0));
    graph[1].add(new Edge(1,2));
    
    graph[2].add(new Edge(2,0));
    graph[2].add(new Edge(2,1));

    graph[3].add(new Edge(3,0));
    graph[3].add(new Edge(3,4));

    graph[4].add(new Edge(4,3));
    
  }


  public static boolean detectCycle(ArrayList<Edge> graph[]) { // T.C - O(V+E)
    boolean [] vis = new boolean[graph.length]; 

    for(int i=0;i<graph.length;i++) {
      if(!vis[i]) {
           if(detectCycleUtil(graph, vis, i, -1)){
              return true;
              // cycle exists in one of the parts
         }
      }
    }

     return false;
  }

  // it is like dfs
  public static boolean detectCycleUtil(ArrayList<Edge> graph[], boolean vis[] , int curr , int par){ // tc = O(V+E) and sc = O(V)
      // It is like tree level order traversal

     //BFS 
    Queue<Integer> q = new LinkedList<>();

    q.add(0); // starting from 0 and we can take any one of the node

    while(!q.isEmpty()){
      int pres = q.remove();
      // do nothing if pres is visited
      
      if(!vis[pres]) {
         vis[pres] = true;

         for(int i=0;i<graph[pres].size();i++) {
            Edge e = graph[pres].get(i);
            
            q.add(e.dest);
            if(!vis[e.dest]) {
                if(detectCycleUtil(graph, vis, e.dest, pres)) {
                    return true;
                }
            } else if(vis[e.dest] && e.dest != par) {
                return true;
            }
         }
      }
    }
    return false;
  }

  // approach2

  static boolean detectCycleInDyrectedGraph(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();

    int indegree[] = new int[n];

    ArrayList<Integer> ans = new ArrayList<>();
    for(int curr=0;curr<n;curr++) {
      for(int conn : adj.get(curr)) {
        indegree[conn]++;
      }
    }

    Queue<Integer> q = new LnkedList<>();
    for(int i=0;i<n;i++) {
      if(indegree[i] == 0) {
        q.add(curr);
      }
    }

    while(q.size() > 0) {
      int curr = q.remove();
      ans.add(curr);

      for(int conn : adj.get(curr)) {
        indegree[conn]--;
        if(indegree[conn] == 0) {
          q.add(conn);
        }
      }
    }

    // if all node are not in ans then there is a cycle
    if(ans.size() != n) {
      return true;
    } else {
      return false;
    }
  }
 public static void main(String[] args){
  // If a graph doesn't  have cycle -> BIPARTITE  
    /*
      
              0---------3
           /  |         |
          /   |         |
        1     |         4
        \     |
         \    |
          \   |
             2
     */
  int v = 5;

  ArrayList<Edge> graph[] = new ArrayList[v];
  createGraph(graph);

  System.out.println(detectCycle(graph));
 }
}
