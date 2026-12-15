import java.util.*;

class Solution {
    private int timer = 1;
    private void dfs(int node, int parent, int[] vis, List<Integer>[] adj, 
                     int[] tin, int[] low, List<List<Integer>> bridges) {
        
        vis[node] = 1;
        tin[node] = low[node] = timer;
        
        timer++;
        
        for (int it : adj[node]) {
            
            if (it == parent) continue;
            
            if (vis[it] == 0) {
                
                dfs(it, node, vis, adj, tin, low, bridges);
                
                low[node] = Math.min(low[it], low[node]);
                
                if (low[it] > tin[node]) {
                    
                    // The edge represents a bridge
                    bridges.add(Arrays.asList(it, node));
                }
            }
            
            else {
                low[node] = Math.min(low[node], tin[it]);
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, 
            List<List<Integer>> connections) {

        
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        
        for (List<Integer> it : connections) {
            int u = it.get(0), v = it.get(1);
            adj[u].add(v);
            adj[v].add(u);
        }
        
        // Visited array
        int[] vis = new int[n];
        
        int[] tin = new int[n];
        
        // To store the lowest time of insert of the nodes
        int[] low = new int[n];
        
        // To store the bridges of the graph
        List<List<Integer>> bridges = new ArrayList<>();
        
        // Start a DFS traversal from node 0 with its parent as -1
        dfs(0, -1, vis, adj, tin, low, bridges);
        
        // Return the computed result
        return bridges;
    }

}