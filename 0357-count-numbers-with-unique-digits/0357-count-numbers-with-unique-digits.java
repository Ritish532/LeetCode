class Solution {
    public int sum;
    public void dfs(int i , int no , boolean[] used){
        if(i >= no) return;
        sum++;
        for(int j = 0 ; j <= 9 ; j++){
            if(!used[j]){
                used[j] = true;
                int k = i*10 + j;
                dfs(k , no , used);
                used[j] = false;
            }
        }
    }
    public int countNumbersWithUniqueDigits(int n) {
        int no = (int) Math.pow(10,n);
        sum = 1;
        boolean[] used = new boolean[10];
        for(int i = 1 ; i <= 9 ; i++){
            if(!used[i]){
                used[i] = true;
                dfs(i , no , used);
                used[i] = false;
            }
        }
        return sum;
    }
}