class Solution {
    public int pivotInteger(int n) {
        int total = n * (n + 1) / 2;
        for(int i = 1; i <= n; i++){
            int sum = i * (i + 1) / 2;
            int rem = total - sum + i;
            if(sum == rem){
                return i;
            }
        }
        return -1;
    }
}
