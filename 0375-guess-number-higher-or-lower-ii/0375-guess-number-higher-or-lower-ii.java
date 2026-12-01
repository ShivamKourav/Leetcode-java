class Solution {
    public int getMoneyAmount(int n) {
        int[][] dp = new int[n+1][n+1];
        return solve(1, n, dp);
    }

    public int solve(int start, int end, int[][]dp) {
        if (start >= end) {
            return 0;
        }
        if(dp[start][end] != 0) return dp[start][end];
        int ans = Integer.MAX_VALUE;
        for (int k = start; k <= end; k++) {
            int left = solve(start, k - 1, dp);
            int right = solve(k + 1, end, dp);
            int cost = k + Math.max(left, right);
            ans = Math.min(ans, cost);
        }
        return dp[start][end] = ans;
    }
}
