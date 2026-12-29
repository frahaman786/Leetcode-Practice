class Solution {
    public int dominantIndex(int[] nums) {
        int max = Integer.MIN_VALUE;
        int index = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
                index = i;
            }
        }
        int SL = Integer.MIN_VALUE;
        for(int i = 0; i  < nums.length; i++){
            if(nums[i] < max && nums[i] > SL){
                SL = nums[i];
            }
        }
        if(max >= 2 * SL){
            return index;
        }
        return -1;
    }
}