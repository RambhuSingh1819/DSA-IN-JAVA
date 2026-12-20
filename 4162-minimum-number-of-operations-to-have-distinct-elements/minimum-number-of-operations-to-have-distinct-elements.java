class Solution {
    public int minOperations(int[] nums) {
        int i = nums.length-1;
        Set<Integer> set = new HashSet<>();
        int ans = 0;
        while(i >= 0){
            if(set.contains(nums[i])){
                if(nums.length <= 3) return ans = 1;
                else{
                    return (i/3)+1;
                }
            }
            set.add(nums[i--]);
        }
        return ans;
    }
}