class Solution {
    public boolean canPartition(int[] nums) {
        int totalsum = 0;
        int  n = nums.length;
        for(int i = 0; i < n; i++){
            totalsum += nums[i];
        }
        if(totalsum % 2 == 1) return false;
        int k = totalsum / 2;
        boolean[] prev = new boolean[k + 1];
        prev[0] = true;
        if(nums[0] <= k) prev[nums[0]] = true;

        for(int ind = 1; ind < n; ind++){
            boolean[] curr = new boolean[k + 1];
            curr[0] = true;
            for(int target = 1; target <= k; target++){
                boolean nottaken = prev[target];
                boolean taken = false;
                if(nums[ind] <= target){
                    taken = prev[target - nums[ind]];
                }
                curr[target] = taken || nottaken;
            }
            prev = curr;
        }
        return prev[k];
    }
}