class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];
        long prefixSum = 0, suffixSum = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            suffixSum += nums[n - 1 - i];
            prefix[i] = prefixSum / (i + 1);
            suffix[n - 1 - i] = suffixSum / (i + 1);
        }
        long min = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {
            long before = prefix[i];
            long after = (i == n - 1) ? 0 : suffix[i + 1];
            long avg = Math.abs(before - after);
            if (avg < min) {
                min = avg;
                index = i;
            }
        }
        return index;
    }
}