class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            if (freq[index] == 0) {
                distinct++;
            }
            freq[index]++;
        }
        if (distinct <= k) {
            return 0;
        }
        Arrays.sort(freq);
        int deletions = 0;
        int remove = distinct - k;
        int i = 26 - distinct;
        while (remove > 0) {
            deletions += freq[i];
            i++;
            remove--;
        }
        return deletions;
    }
}
