class Solution {
    public HashSet<String> set;
    public void dfs(String tiles , int i , String s , boolean[] vis){
        if(i == tiles.length()) return;
        for(int j = 0 ; j < tiles.length() ; j++){
            if(!vis[j]){
                vis[j] = true;
                set.add(s+""+tiles.charAt(j));
                dfs(tiles , i+1 , s+""+tiles.charAt(j) , vis);
                vis[j] = false;
            }
        }
    }
    public int numTilePossibilities(String tiles) {
        set = new HashSet<>();
        boolean[] vis = new boolean[tiles.length()];
        dfs(tiles , 0 , "" , vis);
        return set.size();
    }
}