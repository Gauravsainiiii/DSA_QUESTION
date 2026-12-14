class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverseRows(grid));
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        for (int i = 0; i < m; i++) {
            System.arraycopy(grid[i], 0, dp[i], 0, n);
        }
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    dp[i][j] = Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                    ) + 1;
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }

    private int[][] reverseRows(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }
        return reversed;
    }
}
