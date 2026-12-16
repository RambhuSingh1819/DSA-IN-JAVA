class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n;

        int prevSubLen = 0;
        int i = 0;
        int result = 1;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j + 1] >= nums[j]) {
                j++;
            }

            int len = j - i + 1;

            // Case 1: Extend current non-decreasing segment by 1 (if within bounds)
            result = Math.max(result, Math.min(len + 1, n));

            // Case 2: Merge previous segment and current segment via 1 replacement
            if (i > 0) {
                boolean canReplaceLeftEnd = (prevSubLen == 1) || (i - 2 >= 0 && nums[i - 2] <= nums[i]);
                boolean canReplaceRightStart = (len == 1) || (i + 1 < n && nums[i - 1] <= nums[i + 1]);

                if (canReplaceLeftEnd || canReplaceRightStart) {
                    result = Math.max(result, prevSubLen + len);
                }
            }

            prevSubLen = len;
            i = j + 1;
        }

        return result;
    }
}