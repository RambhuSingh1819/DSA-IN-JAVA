class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if( n <= 1) return n;
        int prev = 0;
        int next = 0;
        int[] freq = new int[128];
        int maxLen  = 1;
        while(next < s.length()){
            char ch = s.charAt(next);
            freq[ch]++;
            while(freq[ch] > 1){
                freq[s.charAt(prev)]--;
                prev++;
            }
            maxLen = Math.max(maxLen,next-prev+1);
            next++;
        }
        return maxLen;
    }
}