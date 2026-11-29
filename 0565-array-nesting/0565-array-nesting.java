class Solution {
    HashSet<Integer> set = new HashSet<>();
    public int dfs(int[] nums , int k){
        int count = 0;
        while(!set.contains(k)){
            set.add(k);
            count++;
            k = nums[k];
        }
        
        return count;
    }
    public int arrayNesting(int[] nums) {
        int max = -1;
        for(int i = 0 ; i < nums.length ; i++)  if(!set.contains(i)) max = Integer.max(max , dfs(nums , i));
        return max;
    }
}