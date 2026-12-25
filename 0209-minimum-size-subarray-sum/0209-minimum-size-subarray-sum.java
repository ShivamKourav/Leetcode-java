class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int result = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        int sum = 0;

        while(right < n) {
            sum += nums[right];

            while(sum >= target) {
                int length = right - left + 1;
                result = Math.min(length, result);

                sum -= nums[left];
                left++;
            }

            right++;
        }

        if(result == Integer.MAX_VALUE)
            return 0;
        else 
            return result;
    }
}