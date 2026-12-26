class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulb = new boolean[101];
        for(int x : bulbs){
            bulb[x] = !bulb[x];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i < 101; i++){
            if(bulb[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}
