class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int cnt1 = 0;
        int cnt2 = 0;

        int num1 = 0;
        int num2 = 0;

        for(int ele : nums){
            if(ele == num1) cnt1++;
            else if(ele == num2) cnt2++;
            else if(cnt1 == 0){
                num1 = ele;
                cnt1 = 1;
            }else if(cnt2 == 0){
                num2 = ele;
                cnt2 = 1;
            }else{
                cnt1--;
                cnt2--;
            }
        }
        List<Integer> list = new ArrayList<>();
        cnt1 = 0;
        cnt2 = 0;
        for(int ele : nums){
            if(ele == num1) cnt1++;
            else if(ele == num2) cnt2++;
        }
        if(cnt1 > n/3) list.add(num1);
        if(cnt2 > n/3) list.add(num2);
        return list;
        
    }
}