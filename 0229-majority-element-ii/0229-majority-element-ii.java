class Solution {
    public List<Integer> majorityElement(int[] nums) {
       int n = nums.length;
        int target = n/3;
        Map<Integer, Integer> freq = new TreeMap<>();
        List<Integer> res = new ArrayList<>();
        for(int values : nums){
            freq.put(values, freq.getOrDefault(values, 0) + 1);
        }
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            if(entry.getValue() > target){
                res.add(entry.getKey());
            }
            if(res.size() == 2){
                break;
            }
        }
        return res;
    }
}