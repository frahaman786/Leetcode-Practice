class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];
        for(int i = 0; i <= n; i++){
            int nums = i;
            int cnt = 0;
            while(nums > 0){
                if(nums % 2 == 1){
                    cnt++;
                }
                nums = nums/2;
            }
            ans[i] = cnt;
        }
        return ans;
    }
}