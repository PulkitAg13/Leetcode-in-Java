class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            long prefixAvg = prefixSum / (i + 1);
            long suffixAvg;
            if (i == n - 1) {
                suffixAvg = 0;
            } else {
                suffixAvg = suffixSum / (n - i - 1);
            }
            long diff = Math.abs(prefixAvg - suffixAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
