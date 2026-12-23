class Solution {
    public int maxScore(int[] nums, int k) {
        int n = nums.length;
        int leftsum = 0;
        int rightsum = 0;
        for(int i = 0; i < k; i++) {
            leftsum += nums[i];
        }
        int max = leftsum;
        int left = k - 1;
        int right = n - 1;
        for(int i = 0; i < k; i++) {
            leftsum -= nums[left];
            rightsum += nums[right];
            max = Math.max(max, leftsum + rightsum);
            left--;
            right--;
        }
        return max;
    }
}