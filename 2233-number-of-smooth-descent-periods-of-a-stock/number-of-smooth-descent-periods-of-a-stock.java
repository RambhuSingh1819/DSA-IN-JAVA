class Solution {
    public long getDescentPeriods(int[] prices) {
        if(prices.length == 0) return 0;
        int left = 0;
        long cnt = 0;
        for(int right = 0; right < prices.length; right++){
            if(right != 0 && prices[right-1] - prices[right] != 1){
                left = right;
            }
            cnt += right - left + 1;
        }
        return cnt;
    }
}