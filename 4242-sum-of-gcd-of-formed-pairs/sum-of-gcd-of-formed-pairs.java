class Solution {
    public int findgcd(int n1, int n2){
        if(n2 == 0) return Math.abs(n1);
        return findgcd(n2, n1 % n2);
    }
    public long gcdSum(int[] nums) {
        int n = nums.length;
        int maxi = 0;
        int[] gcdarr = new int[n];
        for(int i = 0; i < n; i++){
            maxi = Math.max(maxi, nums[i]);
            int ans = findgcd(maxi, nums[i]);
            gcdarr[i] = ans;
        }
        Arrays.sort(gcdarr);
        long ans = 0;
        for(int i = 0; i < n / 2; i++){
            ans += findgcd(gcdarr[i], gcdarr[n - 1 - i]);
        }
        return ans;
    }
}