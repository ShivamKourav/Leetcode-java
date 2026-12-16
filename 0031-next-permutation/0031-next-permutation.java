class Solution {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 1;

        while(i > 0 && nums[i] <= nums[i - 1]) {
            i--;
        }

        if(i > 0) {
            int j = nums.length - 1;

            while(nums[j] <= nums[i - 1]) {
                j--;
            }

            int temp = nums[i - 1];
            nums[i - 1] = nums[j];
            nums[j] = temp;
        }

        int l = i;
        int r = nums.length - 1;

        while(l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;

            l++;
            r--;
        }
    }
}
