class Solution {
    public long maxProduct(int[] nums) {
        int a = Integer.MIN_VALUE;
        int b = Integer.MIN_VALUE;
        int c = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (a == Integer.MIN_VALUE || Math.abs(nums[i]) > Math.abs(a)) {
                c = b;
                b = a;
                a = nums[i];
            }else if (b == Integer.MIN_VALUE || Math.abs(nums[i]) > Math.abs(b)) {
                c = b;
                b = nums[i];
            }else if (c == Integer.MIN_VALUE || Math.abs(nums[i]) > Math.abs(c)) {
                c = nums[i];
            }
        }
        int z = 0;
        int neg = 0;
        if (a == 0) z++;
        if (b == 0) z++;
        if (c == 0) z++;
        if (a < 0) neg++;
        if (b < 0) neg++;
        if (c < 0) neg++;
        if (z >= 2) {
            return 0;
        }
        int p, q, r;
        if (z == 1) {
            if (a == 0) {
                p = a;
                q = b;
                r = c;
            }else if (b == 0) {
                p = b;
                q = a;
                r = c;
            }else {
                p = c;
                q = a;
                r = b;
            }
            if ((q < 0 && r < 0) || (q > 0 && r > 0)) {
                p = 100000;
            }else {
                p = -100000;
            }
        }else {
            if (Math.abs(a) <= Math.abs(b) && Math.abs(a) <= Math.abs(c)) {
                p = a;
                q = b;
                r = c;
            }else if (Math.abs(b) <= Math.abs(a) && Math.abs(b) <= Math.abs(c)) {
                p = b;
                q = a;
                r = c;
            }else {
                p = c;
                q = a;
                r = b;
            }
            if (neg % 2 == 0) {
                if (p < 0) {
                    p = -100000;
                }else {
                    p = 100000;
                }
            }else {
                if (p < 0) {
                    p = 100000;
                }else {
                    p = -100000;
                }
            }
        }
        return (long) p * q * r;
    }
}
