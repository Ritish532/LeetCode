class Solution {
    public String ans;
    public void dfs(String s , int i , int n , HashSet<String> set){
        if(i == n){
            if(!set.contains(s)) ans = new String(s); 
            return;
        }
        dfs(s+"1" , i+1 , n , set);
        dfs(s+"0" , i+1 , n , set);
        return ;
    }
    public String findDifferentBinaryString(String[] nums) {
    int n = nums[0].length();
    HashSet<String> set = new HashSet<>();
    ans = "";
    for(String s : nums) set.add(s);
    dfs("" , 0 , n , set);
    return ans;
    }
}