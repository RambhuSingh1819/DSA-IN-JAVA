class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int i = nums.length-1;
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        while(i >= 0){
            if(set.contains(nums[i])){
                if(n <= 3) return ans = 1;
                else{
                    int len = i + 1;
                    while(len > 0){
                        ans++;
                        len -= 3;
                    }
                    break;
                }
            }
            set.add(nums[i--]);
        }
        return ans;
    }
}