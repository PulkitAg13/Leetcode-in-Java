class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] arr = new int[1000001];
        for(int i = 0; i < nums.length; i++){
            arr[nums[i]] = i;
        }
        for(int i = 0; i < operations.length; i++){
            /* 
            int a = operations[i][0];
            int b = operations[i][1];
            int x = arr[a];
            nums[x] = b;
            arr[b] = x; 
            arr[a] = -1;
            */
            nums[arr[operations[i][0]]] = operations[i][1];
            arr[operations[i][1]] = arr[operations[i][0]];
            arr[operations[i][0]] = -1;
        }
        return nums;
    }
}
