class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        int minRows = m;
        int minCols = n;
        for (int i = 0; i < ops.length; i++) {
            minRows = Math.min(minRows, ops[i][0]);
            minCols = Math.min(minCols, ops[i][1]);
        }
        return minRows * minCols;
    }
}
