class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            int curr = s.charAt(i) - 'a';
            if (!st.isEmpty()) {
                int top = st.peek();
                if (Math.abs(curr - top) == 1 || Math.abs(curr - top) == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(curr);
        }
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append((char)(st.pop() + 'a'));
        }
        return ans.reverse().toString();
    }
}
