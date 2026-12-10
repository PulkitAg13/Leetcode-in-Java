class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for (int i = 0; i < mappings.length; i++) {
            map[mappings[i][0]][mappings[i][1]] = true;
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            if (s.charAt(i) == sub.charAt(0) || map[sub.charAt(0)][s.charAt(i)]) {
                for (int j = 1; j <= sub.length(); j++) {
                    if (j == sub.length()) {
                        return true;
                    }
                    if (s.charAt(i + j) == sub.charAt(j) || map[sub.charAt(j)][s.charAt(i + j)]) {
                        continue;
                    }
                    break;
                }
            }
        }
        return false;
    }
}
