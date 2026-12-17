import java.util.Arrays;

class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        int i = 0;
        long sum = 0;
        int maxFreq = 0;

        for (int j = 0; j < n; j++) {
            sum += nums[j];

            long operationsNeeded = ((long) nums[j] * (j - i + 1)) - sum;
            while (i <= j && operationsNeeded > k) {
                sum -= nums[i];
                i++;
                operationsNeeded = ((long) nums[j] * (j - i + 1)) - sum;
            }

            maxFreq = Math.max(maxFreq, j - i + 1);
        }

        return maxFreq;
    }
}