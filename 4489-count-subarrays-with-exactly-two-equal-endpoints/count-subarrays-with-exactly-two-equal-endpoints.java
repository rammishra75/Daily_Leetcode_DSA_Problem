class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int ans = 0;
        HashSet<Integer> seen = new HashSet<>();
        for(int i = n - 1; i >= 0; i--){
            if(seen.contains(nums[i])) ans++;
            else seen.add(nums[i]);
        }
        return ans;
    }
}