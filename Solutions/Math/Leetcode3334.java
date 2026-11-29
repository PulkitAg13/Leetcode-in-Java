class Solution {
    public long maxScore(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return (long) nums[0] * nums[0];
        }
        long[] prefixGCD = new long[n];
        long[] suffixGCD = new long[n];
        long[] prefixLCM = new long[n];
        long[] suffixLCM = new long[n];
        prefixGCD[0] = nums[0];
        prefixLCM[0] = nums[0];
        suffixGCD[n - 1] = nums[n - 1];
        suffixLCM[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            prefixGCD[i] = findGCD(prefixGCD[i - 1], nums[i]);
            prefixLCM[i] = (prefixLCM[i - 1] / findGCD(prefixLCM[i - 1], nums[i])) * nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            suffixGCD[i] = findGCD(nums[i], suffixGCD[i + 1]);
            suffixLCM[i] = (suffixLCM[i + 1] / findGCD(suffixLCM[i + 1], nums[i])) * nums[i];
        }
        long maxScore = prefixGCD[n - 1] * prefixLCM[n - 1];
        for (int i = 0; i < n; i++) {
            long gcd;
            long lcm;
            if (i == 0) {
                gcd = suffixGCD[i + 1];
                lcm = suffixLCM[i + 1];
            } 
            else if (i == n - 1) {
                gcd = prefixGCD[i - 1];
                lcm = prefixLCM[i - 1];
            } 
            else {
                gcd = findGCD(prefixGCD[i - 1], suffixGCD[i + 1]);
                lcm = (prefixLCM[i - 1] / findGCD(prefixLCM[i - 1], suffixLCM[i + 1])) * suffixLCM[i + 1];
            }
            long score = gcd * lcm;
            maxScore = Math.max(maxScore, score);
        }
        return maxScore;
    }
    private long findGCD(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
