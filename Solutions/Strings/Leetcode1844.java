class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char ch = 'a';
        for(int i = 0; i < s.length(); i++){
            if(i % 2 == 0){
                ch = s.charAt(i);
                sb.append(ch);
            }else{
                char c = s.charAt(i);
                int x = ch - 'a' + c - '0';
                char t = (char)(x + 'a');
                sb.append(t);
            }
        }
        return sb.toString();
    }
}
