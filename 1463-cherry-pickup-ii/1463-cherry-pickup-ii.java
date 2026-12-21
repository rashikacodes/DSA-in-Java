import java.util.*;

class Solution {
    private int func(int n, int m, int[][] matrix) {
        int[][][] dp = new int[n][m][m];
        for (int j1 = 0; j1 < m; j1++) {
            for (int j2 = 0; j2 < m; j2++) {
                if (j1 == j2)
                    dp[n - 1][j1][j2] = matrix[n - 1][j1];
                else
                    dp[n - 1][j1][j2] = matrix[n - 1][j1] + matrix[n - 1][j2];
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j1 = 0; j1 < m; j1++) {
                for (int j2 = 0; j2 < m; j2++) {
                    int maxi = Integer.MIN_VALUE;

                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            int ans;

                            if (j1 == j2)
                                ans = matrix[i][j1];
                            else
                                ans = matrix[i][j1] + matrix[i][j2];
                            if ((j1 + di < 0 || j1 + di >= m) || (j2 + dj < 0 || j2 + dj >= m))
                                ans += -1e9; 
                            else
                                ans += dp[i + 1][j1 + di][j2 + dj]; 
                                
                            maxi = Math.max(ans, maxi); 
                        }
                    }
                    dp[i][j1][j2] = maxi; 
                }
            }
        }
        return dp[0][0][m - 1];
    }
    public int cherryPickup(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        // Return the answer
        return func(n, m, matrix);
    }

}