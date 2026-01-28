import java.util.*;

public class BfsTraversal {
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
     graph[0].add(new Edge(0, 1, 1)); 
     graph[0].add(new Edge(0, 2, 1));

    graph[1].add(new Edge(1,0,1));
    graph[1].add(new Edge(1,3,1));

    graph[2].add(new Edge(2, 0,1));
    graph[2].add(new Edge(2, 4,1 ));

    graph[3].add(new Edge(3, 1, 1));
    graph[3].add(new Edge(3, 4, 1));
    graph[3].add(new Edge(3, 5, 1));

    graph[4].add(new Edge(4, 2, 1));
    graph[4].add(new Edge(4, 3, 1));
    graph[4].add(new Edge(4, 5, 1));

    graph[5].add(new Edge(5, 3, 1));
    graph[5].add(new Edge(5, 4, 1));
    graph[5].add(new Edge(5, 6, 1));

    graph[6].add(new Edge(6, 5, 1));
  }
 
public static void bfs(ArrayList<Edge> graph[]){ // O(V+E)

    // It is like tree level order traversal

    Queue<Integer> q = new LinkedList<>();
    boolean vis[] = new boolean[graph.length];
    q.add(0); // starting from 0 and we can take any one of the node

    while(!q.isEmpty()){
      int curr = q.remove();
      // do nothing if curr is visited
      if(vis[curr] == false){ 
          System.out.print(curr+" "); // step 1 - printing
          vis[curr] = true; // step 2 - changing the value of visited node from false to true

        // now we are adding all the neigbour of curr to queue
        for(int i= 0 ; i<graph[curr].size();i++){ // step 3 - adding neighour of curr to queue
          Edge e = graph[curr].get(i);
          q.add(e.dest); //adding the neighour element
        }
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
    ArrayList<Edge> graph[] = new ArrayList[v]; // initially contains null in each idx
    createGraph(graph);

    bfs(graph);

  }
}
