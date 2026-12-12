class Solution {
    public int count;
    public void dfs(int[][] grid , int i , int j , int rem){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == -1) return ;
        if(grid[i][j] == 2){
            if(rem == 1) count++;
            return;
        }
        int temp = grid[i][j];
        grid[i][j] = -1;
        rem--;
        dfs(grid , i+1 , j , rem);
        dfs(grid , i-1 , j , rem);
        dfs(grid , i , j-1 , rem);
        dfs(grid , i , j+1 , rem);
        grid[i][j] = temp;
    }
    public int uniquePathsIII(int[][] grid) {
        int sr = 0 , sc = 0 , rem = 0;
        for(int i = 0 ; i < grid.length; i++)
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j] != -1) rem++;
                if(grid[i][j] == 1){
                    sr = i;
                    sc = j;
                }
            }
        count = 0;
        dfs(grid , sr , sc , rem);
        return count;
    }
}