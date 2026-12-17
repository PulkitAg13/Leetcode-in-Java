class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 1;
            }
        }
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 1;
            }
        }
        int max = 1;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                max = Math.max(max, 1 + suffix[i + 1]);
            } else if (i == n - 1) {
                max = Math.max(max, prefix[i - 1] + 1);
            } else {
                if (nums[i - 1] <= nums[i + 1]) {
                    max = Math.max(max, prefix[i - 1] + 1 + suffix[i + 1]);
                } else {
                    max = Math.max(max, prefix[i - 1] + 1);
                    max = Math.max(max, suffix[i + 1] + 1);
                }
            }
        }
        return max;
    }
}
