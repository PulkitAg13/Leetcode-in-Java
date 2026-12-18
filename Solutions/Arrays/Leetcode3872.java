class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            if (i > 1 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 2;
            }
        }
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i < n - 2 && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 2;
            }
        }
        int max = 1;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, prefix[i]);
        }
        if (max == n) {
            return n;
        }
        max++;
        for (int i = 1; i < n - 1; i++) {
            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 != 0) {
                continue;
            }
            diff /= 2;
            boolean left = false;
            boolean right = false;
            if (i > 1 && nums[i - 1] - nums[i - 2] == diff) {
                left = true;
                max = Math.max(max, prefix[i - 1] + 2);
            }
            if (i < n - 2 && nums[i + 2] - nums[i + 1] == diff) {
                right = true;
                max = Math.max(max, suffix[i + 1] + 2);
            }
            if (left && right) {
                max = Math.max(max, prefix[i - 1] + suffix[i + 1] + 1);
            }
        }
        return max;
    }
}
