class Solution {
    public boolean dfs(int i , int n , String s , int sum){
        if(i == s.length()){
            return (sum == n);
        }
        for(int j = i ; j < s.length() ; j++){
            if(dfs(j+1 , n , s , sum + Integer.parseInt(s.substring(i , j+1)))) return true;
        }
        return false;
    }
    public int punishmentNumber(int n) {
        int sum = 0;
        for(int i = 1 ; i <= n ; i++){
            if(dfs(0 , i ,""+ i*i , 0)){
                sum += (i*i);
            }
        }
        return sum;
    }
}