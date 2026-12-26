class Solution {
    public int repeatedNTimes(int[] nums) {
        int n = nums.length/2;
        for(int i = 0 ; i < nums.length ; i++){
            int count = 1;
            int ele = nums[i];
            for(int j = i + 1 ; j < nums.length ; j++){
                if(nums[j] == ele) count++;
            }
            if(count == n) return ele;
        }
        return -1;
    }
}