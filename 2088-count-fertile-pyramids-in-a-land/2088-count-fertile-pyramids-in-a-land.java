class Solution {
    public int dfs(int i , int j ,int[][] grid , int[][] dp , int dir){
        if(i >= grid.length || i < 0 || j >= grid[0].length || j < 0) return 0;
        if(grid[i][j] == 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];

        if(i+dir < 0 || i+dir >= grid.length) return dp[i][j] = 1;
        if(grid[i+dir][j] == 0) return dp[i][j] = 1;

        int a = dfs(i+dir , j-1 , grid , dp , dir);
        int b = dfs(i+dir , j+1 , grid , dp , dir);

        return dp[i][j] = 1 + Math.min(a , b);
    }
    public int countPyramids(int[][] grid) {
        int count = 0;
        int n = grid.length , m = grid[0].length;
        int[][] dp1 = new int[n][m];
        int[][] dp2 = new int[n][m];

        for(int[] row : dp1) Arrays.fill(row , -1);
        for(int[] row : dp2) Arrays.fill(row , -1);

        for(int i = 0;  i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 1){
                    count += dfs(i , j , grid , dp1 ,  1) -1;
                    count += dfs(i , j , grid , dp2 , -1) -1;
                }
            }
        }
        return count;
    }
}