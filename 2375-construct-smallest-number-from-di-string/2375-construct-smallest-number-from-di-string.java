class Solution {
    public StringBuilder sb;
    public void dfs(int i , int st , int end , String p , boolean[] vis , StringBuilder s){
        if(s.length() == p.length()+1){
            if(sb.length() == 0 || s.toString().compareTo(sb.toString()) < 0) sb = new StringBuilder(s);
            return;
        }
        for(int j = st; j <= end ; j++){
            if(!vis[j]){
                vis[j] = true;
                s.append(""+j);
                if(i == p.length()) dfs(i+1 , 1 , 9 , p , vis , s);
                else if(p.charAt(i) == 'I') dfs(i+1 , j+1 , 9 , p , vis , s);
                else dfs(i+1 , 1 , j-1 , p , vis , s);
                s.deleteCharAt(s.length()-1);
                vis[j] = false;
            }
        }
    }
    public String smallestNumber(String p) {
        sb = new StringBuilder();
        boolean[] vis = new boolean[10];
        dfs(0 , 1 , 9 , p , vis , new StringBuilder());
        return sb.toString();
    }
}