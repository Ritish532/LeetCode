class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int j = 0 , n = nums.length , max = 0 , count = 0;
        while(j < n){
            if(nums[j] == 1){
                count++;
                j++;
            }
            else{
                max = Math.max(max , count);
                count = 0; 
                j++;
            }
        }
        max = Math.max(max , count);
        return max;
    }
}