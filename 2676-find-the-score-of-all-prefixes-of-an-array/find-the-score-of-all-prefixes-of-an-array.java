class Solution {
    public long[] findPrefixScore(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];
        long score = 0;
        int max = nums[0];
        for(int i = 0; i < n; i++){
            max = Math.max(max, nums[i]);
            long curr = max + nums[i];
            score += curr;
            ans[i] = score;
        }
        return ans;
    }
}