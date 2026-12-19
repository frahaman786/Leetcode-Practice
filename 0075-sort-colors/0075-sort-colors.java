class Solution {
    public void sortColors(int[] nums) {
        int zeroCount = 0;
        int oneCount = 0;
        int twoCount = 0;
        for(int value : nums){
            if(value == 0){
                zeroCount++;
            }else if(value == 1){
                oneCount++;
            }else{
                twoCount++;
            }
        }
        int index = 0;
        for(int count = 0; count < zeroCount; count++){
            nums[index] = 0;
            index++;
        }
        for(int count = 0; count < oneCount; count++){
            nums[index] = 1;
            index++;
        }
        for(int count = 0; count < twoCount; count++){
            nums[index] = 2;
            index++;
        }
    }
}