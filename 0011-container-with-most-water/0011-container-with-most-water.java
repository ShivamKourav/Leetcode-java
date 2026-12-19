class Solution {
    public int maxArea(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int water = 0;
        while(left<=right){
            int area = (right-left)*Math.min(nums[left],nums[right]);
            if(area > water){
                water = area;
            }
            if(nums[left] > nums[right]){
                right--;
            }
            else{
                left++;
            }
        }
        return water;
    }
}