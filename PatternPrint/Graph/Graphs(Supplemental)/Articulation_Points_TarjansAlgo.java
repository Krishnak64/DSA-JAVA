import java.util.*;
public class Articulation_Points_TarjansAlgo {
    public static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));
        

        graph[4].add(new Edge(4, 3));
    }

    // O(V+E)
     static void dfs(ArrayList<Edge> graph[], int curr, int par, int[] dt,
                       int[] low, int time, boolean[] vis,boolean[] ap ) {
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;
        int children = 0;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            int neigh = e.dest;

            if (neigh == par) { // Parent check (ignour condition)
                continue;
            }

            if (vis[neigh]) { // Back-edge to an already visited neighbor
                low[curr] = Math.min(low[curr], dt[neigh]);
            } else { // Unvisited neighbor if(!vis[neigh])
                dfs(graph, neigh, curr, dt, low,time, vis, ap);
                low[curr] = Math.min(low[curr], low[neigh]);

                if(par != -1 && dt[curr] <= low[neigh])  {
                    //System.out.println("Ap : " +curr);
                     ap[curr] = true;
                }
                children++;
            }
        }

        if(par == -1 && children > 1) {
            //System.out.println("Ap : " +curr);
            ap[curr] = true;
        }
    }

    // only forundirected graph --- O(V+EA)
    static void getAP(ArrayList<Edge> graph[], int v) {
        int[] dt = new int[v];
        int[] low = new int[v];
        boolean[] vis = new boolean[v];
        boolean[] ap = new boolean[v]; // some time java repeate the same value multiple time the it help us to give single value at a time
        int time = 0;

        for (int i = 0; i < v; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, dt, low, time, vis, ap);
            }
        }

        // printing all ap points
        for (int i = 0; i < v; i++) {
            if (ap[i]) {
                System.out.println("AP : " +i);
            }   
        }
    }

    public static void main(String[] args) {
        int v = 5;
        ArrayList<Edge> graph[] = new ArrayList[v];
        createGraph(graph);

        getAP(graph, v);     
    }
}
