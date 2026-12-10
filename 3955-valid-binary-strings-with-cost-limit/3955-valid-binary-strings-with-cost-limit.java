class Solution {
    public List<String> ans;
    public void dfs(int n , int k , String s){
        if(s.length() == n){
            int cost = 0;
            for(int i = 1; i < s.length() ; i++){
                if(s.charAt(i) == '1' && s.charAt(i) == s.charAt(i-1)) return;
                if(s.charAt(i) == '1') cost += i;
            }
            if(cost > k) return;
            ans.add(new String(s));
            return;
        }
        dfs(n , k , s+""+0);
        dfs(n , k , s+""+1);
        return;
    }
    public List<String> generateValidStrings(int n, int k) {
        ans = new ArrayList<>();
        dfs(n , k , "");
        return ans;
    }
}