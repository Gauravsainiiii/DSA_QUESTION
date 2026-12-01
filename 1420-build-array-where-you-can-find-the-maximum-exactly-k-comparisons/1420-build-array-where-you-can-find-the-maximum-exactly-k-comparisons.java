class Solution {
    public int numOfArrays(int n, int m, int k) {
        final int MOD = 1_000_000_007;
        long[][][] dp = new long[n + 1][m + 1][k + 1];
        long[][][] prefix = new long[n + 1][m + 1][k + 1];
        for (int j = 1; j <= m; j++) {
            dp[1][j][1] = 1;
            prefix[1][j][1] = j; 
        }

        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                for (int cost = 1; cost <= k; cost++) {
                    dp[i][j][cost] = (j * dp[i - 1][j][cost]) % MOD;

                    dp[i][j][cost] = (dp[i][j][cost] + prefix[i - 1][j - 1][cost - 1]) % MOD;
                    prefix[i][j][cost] = (prefix[i][j - 1][cost] + dp[i][j][cost]) % MOD;
                }
            }
        }
        return (int) prefix[n][m][k];
    }
}
