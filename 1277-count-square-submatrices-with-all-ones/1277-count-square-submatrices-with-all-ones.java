class Solution {
    public int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows][cols];
        int totalSquares = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (matrix[row][col] == 0) {
                    dp[row][col] = 0;
                }
                else if (row == 0 || col == 0) {
                    dp[row][col] = 1;
                }
                else {
                    dp[row][col] = 1 + Math.min(
                        dp[row - 1][col],
                        Math.min(dp[row][col - 1], dp[row - 1][col - 1])
                    );
                }

                totalSquares += dp[row][col];
            }
        }

        return totalSquares;
    }
}

