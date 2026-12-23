class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeenOfChar = new int[26];
        Arrays.fill(lastSeenOfChar,-1);

        long total = 0;
        for(int i = 0; i < n; i++){
            int idxChar = s.charAt(i)-'a';
            long left = i - lastSeenOfChar[idxChar];
            long right = n - i;
            total += (right * left);
            lastSeenOfChar[idxChar] = i;
        }
        return total;
    }
}