class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int cumsum = 0;
        int result = 0;
        map.put(0,1);
         for(int i=0; i<nums.length; i++){
            cumsum = cumsum + nums[i];
            if(map.containsKey(cumsum - goal)){
                result += map.get(cumsum-goal);
            }
            map.put(cumsum, map.getOrDefault(cumsum, 0) + 1);
        }
        return result;
    }
}