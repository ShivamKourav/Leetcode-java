class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long mindiff = Long.MAX_VALUE;
        int minIndex = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }
        long sum2 = 0;
        for (int i = 0; i < n; i++) {
            sum2 += nums[i];
            long leftAvg = sum2 / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (sum - sum2) / (n - i - 1);
            }
            long mindiff2 = Math.abs(leftAvg - rightAvg);
            if (mindiff2 < mindiff) {
                mindiff = mindiff2;
                minIndex = i;
            }
        }
        return minIndex;
    }
}
