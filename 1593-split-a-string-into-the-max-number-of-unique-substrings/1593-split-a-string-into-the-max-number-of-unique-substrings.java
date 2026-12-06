class Solution {
    public int max;
    public void dfs(String s , int i , HashSet<String> set){
        if(i == s.length()){
            max = Math.max(max , set.size());
            return;
        }
        for(int j = i ; j < s.length() ; j++){
            String a = s.substring(i , j+1);
            if(!set.contains(a)){
                set.add(a);
                dfs(s , j+1 , set);
                set.remove(a);
            }
        }
    }
    public int maxUniqueSplit(String s) {
        max = 0;
        dfs(s , 0 , new HashSet<>());
        return max;
    }
}