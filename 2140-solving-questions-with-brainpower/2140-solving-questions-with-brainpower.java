class Solution {
    public long mostPoints(int[][] nums) {
        long[] dp = new long[nums.length+1];
        Arrays.fill(dp,-1);
        return solve(0,nums,dp);
    }
    public long solve(int i, int[][] nums, long[] dp){
        if(i >= nums.length) return 0;
        if(dp[i] != -1) return dp[i];
        long pick = nums[i][0] + solve(i+nums[i][1]+1, nums, dp);
        long skip = solve(i+1, nums, dp);
        return dp[i] = Math.max(pick,skip);
    }
}