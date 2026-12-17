class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] mx = new int[n];
        int[] mn = new int[n];
        for(int i = 0; i < n; i++){
            if(i == 0) mx[i] = nums[i];
            else mx[i] = Math.max(mx[i - 1], nums[i]);
        }
        for(int i = n - 1; i >= 0; i--){
            if(i == n - 1) mn[i] = nums[n - 1];
            else mn[i] = Math.min(mn[i + 1], nums[i]);
        }
        for(int i = 0; i < n; i++){
            if(mx[i] - mn[i] <= k) return i;
        }
        return -1;
    }
}