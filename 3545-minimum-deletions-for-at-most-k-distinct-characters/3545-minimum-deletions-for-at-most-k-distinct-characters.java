class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch , 0) + 1);
        }
        ArrayList<Integer> arr = new ArrayList<>(map.values());
        Collections.sort(arr);
        int ans =  0;
        for(int i = 0; i < map.size()-k ; i++) ans += arr.get(i);
        return ans;
    }
}