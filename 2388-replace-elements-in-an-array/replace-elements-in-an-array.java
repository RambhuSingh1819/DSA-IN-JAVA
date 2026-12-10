class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {

            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            if (map.containsKey(oldVal)) {
                int index = map.get(oldVal);

                nums[index] = newVal;

                map.remove(oldVal);
                map.put(newVal, index);
            }
        }

        return nums;
    }
}