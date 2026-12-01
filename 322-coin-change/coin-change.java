class Solution {
    public int findmin(int ind, int[] coins, int target, int[][] dp){
        if(ind == 0){
            if(target % coins[0] == 0) return target / coins[0];
            return (int)Math.pow(10, 9);
        }
        if(dp[ind][target] != -1) return dp[ind][target];
        int nottake = 0 + findmin(ind - 1, coins, target, dp);
        int take = (int) Math.pow(10, 9);
        if(coins[ind] <= target){
            take = 1 + findmin(ind, coins, target - coins[ind], dp);
        }
        return dp[ind][target] = Math.min(take, nottake);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for(int[] row : dp) Arrays.fill(row, -1);
        int ans = findmin(n - 1, coins, amount, dp);
        if(ans >= Math.pow(10, 9)) return -1;
        return ans;
    }
}