class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int minSum = Integer.MAX_VALUE;
        Integer[][] dp = new Integer[n][n];

        for (int col = 0; col < n; col++) {
            minSum = Math.min(minSum, solve(0, col, matrix, dp));
        }
        return minSum;
    }

    public int solve(int r, int c, int[][] matrix, Integer[][] dp) {
        int n = matrix.length;

        if (c < 0 || c >= n) {
            return Integer.MAX_VALUE;
        }

        if (r == n - 1) {
            return matrix[r][c];
        }

        if (dp[r][c] != null) {
            return dp[r][c];
        }

        int leftDiagonal = solve(r + 1, c - 1, matrix, dp);
        int straight = solve(r + 1, c, matrix, dp);
        int rightDiagonal = solve(r + 1, c + 1, matrix, dp);

        return dp[r][c] = matrix[r][c] + Math.min(straight, Math.min(leftDiagonal, rightDiagonal));
    }
}