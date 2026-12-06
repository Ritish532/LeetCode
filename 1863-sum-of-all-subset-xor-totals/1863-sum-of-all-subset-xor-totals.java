class Solution {
    public int sum;
    public void dfs(int i , int x , int[] nums){
        if(i == nums.length){
            sum += x;
            return;
        }
        dfs(i+1 , x^nums[i] , nums);
        dfs(i+1 , x , nums);
    }
    public int subsetXORSum(int[] nums) {
        sum = 0;
        dfs(0 , 0 , nums);
        return sum;
    }
}