
class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        
        boolean[][] visited = new boolean[n][n];
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );
        pq.offer(new int[]{grid[0][0], 0, 0});
        
        visited[0][0] = true;
        
        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int cost = top[0];
            int r = top[1];
            int c = top[2];
            if (r == n - 1 && c == n - 1) {
                return cost;
            }
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    int newCost = Math.max(cost, grid[nr][nc]);
                    pq.offer(new int[]{newCost, nr, nc});
                }
            }
        }
        
        return -1;
    }
}
