class Solution {
    public int maxSubArray(int[] nums) {
        int totalMax = Integer.MIN_VALUE;
        int sum = 0;
        for(int ele : nums){
            sum += ele;
            totalMax = Math.max(totalMax,sum);
            if(sum < 0) sum = 0;
        }
        return totalMax;
    }
}