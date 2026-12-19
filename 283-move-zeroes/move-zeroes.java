class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int i = 0;
       
        int j = i;
        while(j < n){
            if(nums[j] != 0){
                swap(i,j,nums);
                i++;
            }
            j++;
        }
        return;
    }
    public void swap(int i , int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}