class Solution {
    public long zeroFilledSubarray(int[] nums) {
        int n = nums.length;
        long cnt = 0;
        int right = 0;
        while(right < n){
            while(right < n && nums[right] != 0) right++;
            if(right == n) return cnt;
            int left = right;
            while(right < n && nums[right] == 0){
                cnt += right - left + 1;
                right++;
            }
        }
        return cnt;
    }
}