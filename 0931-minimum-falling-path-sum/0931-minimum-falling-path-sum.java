class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;

        int[][] dp = new int[n][n];
        boolean[][] visited = new boolean[n][n];

        int ans = Integer.MAX_VALUE;

        for(int j = 0; j < n; j++){
            ans = Math.min(ans, solve(0, j, matrix, dp, visited));
        }

        return ans;
    }

    public int solve(int i, int j, int[][] matrix,
                     int[][] dp, boolean[][] visited) {

        int n = matrix.length;

        if(j < 0 || j >= n) return 1000000000;

        if(i == n-1) return matrix[i][j];

        if(visited[i][j]) return dp[i][j];

        visited[i][j] = true;

        int down = solve(i+1, j, matrix, dp, visited);
        int left = solve(i+1, j-1, matrix, dp, visited);
        int right = solve(i+1, j+1, matrix, dp, visited);

        return dp[i][j] = matrix[i][j] +
                Math.min(down, Math.min(left, right));
    }
}
