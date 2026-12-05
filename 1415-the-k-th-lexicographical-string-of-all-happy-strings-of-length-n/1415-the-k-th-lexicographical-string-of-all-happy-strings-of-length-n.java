class Solution {
    public List<String> ans;
    public void dfs(int n , String s){
        if(s.length() > n) return;
        if(s.length() == n){
            String r = new String(s);
            ans.add(r);
            return;
        }
        if(s.length() == 0){
            dfs(n , s+"a");
            dfs(n , s+"b");
            dfs(n , s+"c");
        }
        else{
            if(s.charAt(s.length()-1) == 'a'){
                dfs(n , s+"b");
                dfs(n , s+"c");
            }
            else if(s.charAt(s.length()-1) == 'b'){
                dfs(n , s+"a");
                dfs(n , s+"c");
            }
            else{
                dfs(n , s+"a");
                dfs(n , s+"b");
            }
        }
    }
    public String getHappyString(int n, int k) {
        ans = new ArrayList<>();
        dfs(n , "");
        System.out.print(ans);
        if(k > ans.size()) return "";
        return ans.get(k-1);
    }
}