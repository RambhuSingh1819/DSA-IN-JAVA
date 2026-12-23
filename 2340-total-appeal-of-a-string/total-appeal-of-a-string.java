class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] prev = new int[n];
        int[] next = new int[n];

        int[] lastSeenOfChar = new int[26];
        Arrays.fill(lastSeenOfChar,-1);


        for(int i = 0; i < n; i++){
            int c = s.charAt(i)-'a';
            prev[i] = lastSeenOfChar[c];
            lastSeenOfChar[c] = i;
        }
        long total = 0;
        for(int i = 0; i < n; i++){
            long left = i - prev[i];
            long right = n-i;
            total += (right * left);
        }
        return total;
    }
}