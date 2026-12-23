class Solution {
    public int uniqueLetterString(String s) {

        int n = s.length();

        int[] prev = new int[n];
        int[] next = new int[n];

        int[] charIdx = new int[26];
        Arrays.fill(charIdx,-1);
        for(int i = 0; i < n; i++){
            int c = s.charAt(i)-'A';
            prev[i] = charIdx[c];
            charIdx[c] = i;
        }
        Arrays.fill(charIdx,n);
        for(int i = n-1; i >= 0; i--){
            int c = s.charAt(i)-'A';
            next[i] = charIdx[c];
            charIdx[c] = i;
        }

        long total = 0;
        for(int i = 0; i < n;i++){
            total += (long)((i - prev[i])*(next[i]-i));
        }
        return (int)total; 
    }
}