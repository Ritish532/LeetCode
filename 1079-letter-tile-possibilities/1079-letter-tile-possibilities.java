class Solution {
    public HashSet<String> set;
    public void dfs(String tiles , String s , boolean[] vis){
        for(int j = 0 ; j < tiles.length() ; j++){
            if(!vis[j]){
                vis[j] = true;
                set.add(s+""+tiles.charAt(j));
                dfs(tiles , s+""+tiles.charAt(j) , vis);
                vis[j] = false;
            }
        }
    }
    public int numTilePossibilities(String tiles) {
        set = new HashSet<>();
        boolean[] vis = new boolean[tiles.length()];
        dfs(tiles 
        , "" , vis);
        return set.size();
    }
}