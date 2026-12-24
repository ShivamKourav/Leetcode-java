class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int odd = 0;
        int prevcount = 0;
        int count = 0;
        
        int i = 0;
        int j = 0;
        while(j<n){
            if(nums[j] % 2 != 0){
                odd++;
                prevcount = 0;
            }
            while(i<n && odd == k){
                prevcount++;
                if(nums[i] % 2 != 0){
                    odd--;
                }
                i++;
            }
            count += prevcount;
            j++;
        } 
        return count;
    }
}