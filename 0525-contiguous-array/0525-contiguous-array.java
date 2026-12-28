class Solution {
    public int findMaxLength(int[] nums) {
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) nums[i] = -1;
        }
        int max = 0;
        int cumsum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0; i<nums.length; i++){
            cumsum += nums[i];
            if(map.containsKey(cumsum)){
                max = Math.max(max,i-map.get(cumsum));
            }
            else map.put(cumsum, i);

        }
        return max;
    }
}