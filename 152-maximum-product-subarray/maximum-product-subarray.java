class Solution {
    public int maxProduct(int[] nums) {
        int posPro = 1;
        int negPro = 1;
        int maxPro = Integer.MIN_VALUE;
        for(int ele : nums){
            if(ele < 0){
                int temp = posPro;
                posPro = negPro;
                negPro = temp;
            }
            posPro = Math.max(ele,posPro*ele);
            negPro = Math.min(ele,negPro*ele);
            maxPro = Math.max(maxPro,posPro);
        }
        return maxPro;
    }
}