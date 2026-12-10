class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length; i++){
            map.put(nums[i] , i);
        }
        for(int[] pair : operations){
            int ele = pair[0];
            int rep = pair[1];

            int idx = map.get(ele);
            nums[idx] = rep;
            
            map.put(rep , idx);
        }

        return nums;
    }
}