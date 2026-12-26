class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0 ; i < bulbs.size() ; i++){
            if(map.containsKey(bulbs.get(i))){
                if(map.get(bulbs.get(i)) == 1) map.put(bulbs.get(i) , 0);
                else map.put(bulbs.get(i) , 1);
            }
            else map.put(bulbs.get(i) , 1);
        }
        List<Integer> ans = new ArrayList<>();
        for(int ele : map.keySet()){
            if(map.get(ele) == 1) ans.add(ele);
        }
        Collections.sort(ans);
        return ans;
    }
}