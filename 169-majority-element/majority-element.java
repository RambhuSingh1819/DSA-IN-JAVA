class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int candidate = 0;
        for(int ele : nums){
            if(cnt == 0) candidate = ele;
            cnt += (ele == candidate) ? 1 : -1;
        }
        return candidate;
    }
}