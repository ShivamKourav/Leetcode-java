class Solution {
    public int binarysearch(int[] nums, int target, int left, int right) {
        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public int findPivot(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        if(nums[left] <= nums[right])
            return right;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(mid + 1 < nums.length && nums[mid] > nums[mid + 1])
                return mid;

            if(mid - 1 >= 0 && nums[mid] < nums[mid - 1])
                return mid - 1;

            if(nums[left] <= nums[mid])
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        int pivot = findPivot(nums);

        if(nums[0] <= target && target <= nums[pivot]) {
            return binarysearch(nums, target, 0, pivot);
        }
        else {
            return binarysearch(nums, target, pivot + 1, nums.length - 1);
        }
    }
}
