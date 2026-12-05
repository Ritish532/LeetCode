class CombinationIterator {
    public List<String> ans;
    public int index;
    public void dfs(String chr , int i , int n , String s){
        if(s.length() == n) {
            ans.add(s);
            return;
        }
        for(int j = i ; j < chr.length() ; j++){
            dfs(chr , j+1 , n , s+""+chr.charAt(j));
        }
    }
    public CombinationIterator(String characters, int combinationLength) {
        index = 0;
        ans = new ArrayList<>();
        dfs(characters , 0 , combinationLength , "");
    }
    
    public String next() {
        return ans.get(index++);
    }
    
    public boolean hasNext() {
        return (index < ans.size());
    }
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */