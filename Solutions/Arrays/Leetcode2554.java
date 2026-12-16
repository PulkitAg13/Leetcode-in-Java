class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        boolean[] arr = new boolean[10001];
        for(int num : banned){
            arr[num] = true;
        }
        int count = 0;
        for(int i = 1; i <= n; i++){
            if(arr[i]){
                continue;
            }
            maxSum -= i;
            if(maxSum < 0){
                break;
            }
            count++;
        }
        return count;
    }
}
