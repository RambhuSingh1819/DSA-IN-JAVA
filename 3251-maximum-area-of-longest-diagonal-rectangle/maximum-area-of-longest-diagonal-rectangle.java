class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        long maxDiagSq = 0;
        int maxArea = 0;

        for (int[] rect : dimensions) {
            long l = rect[0];
            long w = rect[1];
            long diagSq = l * l + w * w;
            int area = (int) (l * w);

            if (diagSq > maxDiagSq) {
                maxDiagSq = diagSq;
                maxArea = area;
            } else if (diagSq == maxDiagSq && area > maxArea) {
                maxArea = area;
            }
        }

        return maxArea;
    }
}