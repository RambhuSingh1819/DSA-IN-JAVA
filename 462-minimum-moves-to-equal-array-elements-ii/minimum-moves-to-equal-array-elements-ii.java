class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int mid;
        if(n % 2 == 0){
            mid = ((n/2)+(n/2+1))/2;
        }else mid = n/2;
        int num = nums[mid];
        int i = 0;
        int j = n-1;
        int cnt = 0;
        while(i < mid){
            cnt += nums[mid]-nums[i];
            i++;
        }
        while(j > mid){
            cnt += nums[j]-nums[mid];
            j--;
        }
        return cnt;
    }
}