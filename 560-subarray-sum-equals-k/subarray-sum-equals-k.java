class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int currSum = 0;
        int cnt = 0;
        for(int ele : nums){
            currSum += ele;
            if(map.containsKey(currSum - k)){
                cnt += map.get(currSum - k);
            }
            map.put(currSum,map.getOrDefault(currSum,0)+1);
        }
        return cnt;
    }
}