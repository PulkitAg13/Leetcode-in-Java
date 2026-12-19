class Solution {
    public String smallestString(String s) {
        char[] arr = s.toCharArray();
        boolean flag = false;
        int start = -1;
        int end = arr.length;
        for (int i = 0; i < arr.length; i++) {
            if (!flag && arr[i] != 'a') {
                flag = true;
                start = i;
            }else if (flag && arr[i] == 'a') {
                end = i;
                break;
            }
        }
        if (!flag) {
            arr[arr.length - 1] = 'z';
            return new String(arr);
        }
        for (int i = start; i < end; i++) {
            arr[i]--;
        }
        return new String(arr);
    }
}
