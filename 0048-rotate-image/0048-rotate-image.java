class Solution {
    public void rotate(int[][] nums) {
        int n = nums.length;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                int temp = nums[i][j];
                nums[i][j] = nums[j][i];
                nums[j][i] = temp;
            }
        }
        for(int i=0; i<n; i++){
            int k = n-1;
            for(int j=0; j<n/2; j++){
                int temp = nums[i][j];
                nums[i][j] = nums[i][k];
                nums[i][k] = temp;
                k--;
            }
        }
    }
}