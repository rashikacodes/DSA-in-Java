
import java.util.*;

class Solution {

    private int[] delRow = {-1, -1, 0, 1, 1, 1, 0, -1};
    private int[] delCol = {0, 1, 1, 1, 0, -1, -1, -1};

    private boolean isValid(int row, int col, int n, int m) {
        return row >= 0 && row < n && col >= 0 && col < m;
    }

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // Check if source or destination is blocked
        if (grid[0][0] == 1 || grid[n - 1][m - 1] == 1)
            return -1;

        Queue<int[]> q = new LinkedList<>();

        int[][] dist = new int[n][m];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dist[0][0] = 1;

        q.add(new int[]{1, 0, 0});

        while (!q.isEmpty()) {

            int[] it = q.poll();

            int dis = it[0];
            int row = it[1];
            int col = it[2];

            // Destination reached
            if (row == n - 1 && col == m - 1)
                return dis;

            for (int i = 0; i < 8; i++) {

                int newRow = row + delRow[i];
                int newCol = col + delCol[i];

                if (isValid(newRow, newCol, n, m) &&
                    grid[newRow][newCol] == 0 &&
                    dis + 1 < dist[newRow][newCol]) {

                    dist[newRow][newCol] = dis + 1;

                    q.add(new int[]{dis + 1, newRow, newCol});
                }
            }
        }

        return -1;
    }
}
