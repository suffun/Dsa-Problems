class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        ArrayList<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int ans = 0;
        int distinct = map.size();
        int i = 0;
        while (distinct > k) {
            ans += freq.get(i);
            distinct--;
            i++;
        }
        return ans;
    }
}