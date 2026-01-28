import java.util.*;

public class TarjansAlgorithm_BridgeInGraph {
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
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
    }

    // A static time variable to be shared across all recursive calls
    private static int time = 0;

    static void dfs(ArrayList<Edge> graph[], int curr, int par, int[] dt, int[] low, boolean[] vis) {
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            int neigh = e.dest;

            if (neigh == par) { // Parent check
                continue;
            }

            if (vis[neigh]) { // Back-edge to an already visited neighbor
                low[curr] = Math.min(low[curr], dt[neigh]);
            } else { // Unvisited neighbor if(!vis[neigh])
                dfs(graph, neigh, curr, dt, low, vis);
                low[curr] = Math.min(low[curr], low[neigh]);

                // Bridge condition
                if (dt[curr] < low[neigh]) {
                    System.out.println("Bridge : " + curr + " ---- " + neigh);
                }
            }
        }
    }

    // only forundirected graph --- O(V+EA)
    static void tarjanBridge(ArrayList<Edge> graph[], int v) {
        int[] dt = new int[v];
        int[] low = new int[v];
        boolean[] vis = new boolean[v];
        time = 0; // Reset time for each run

        for (int i = 0; i < v; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, dt, low, vis);
            }
        }
    }

    public static void main(String[] args) {
        int v = 6;
        ArrayList<Edge> graph[] = new ArrayList[v];
        createGraph(graph);

        tarjanBridge(graph, v);
    }
}