class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int target = n/3;
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < n; i++){
            int k = nums[i];
            int freq = 0;
            for(int j = 0; j < n; j++){
                if(nums[j] == k){
                    freq++;
                }
            }
            if(freq > target && !res.contains(k)){
                res.add(k);
            }
            if(res.size() == 2){
                break;
            }
        }
        return res;
    }
}