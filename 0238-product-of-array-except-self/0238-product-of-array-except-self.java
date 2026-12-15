class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] preproduct = new int[n];
        preproduct[0] = 1;
        int[] postproduct = new int[n];
        postproduct[n-1] = 1;
        for(int i=1; i<n; i++){
            preproduct[i] = preproduct[i-1] * nums[i-1];
        }
        for(int i=n-2; i>=0; i--){
            postproduct[i] = postproduct[i+1] * nums[i+1];
        }
        int[] ans = new int[n];
        for(int i=0; i<n; i++){
            ans[i] = preproduct[i] * postproduct[i];
        }
        return ans;
    }
}