class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int bulb : bulbs) {
            map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> mp : map.entrySet()) {
            if(mp.getValue() % 2 != 0) {
                ans.add(mp.getKey());
            }
        }

        Collections.sort(ans);

        return ans;
    }
}