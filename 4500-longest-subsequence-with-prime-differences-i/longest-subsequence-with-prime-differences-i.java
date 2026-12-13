class Solution {
    public boolean isPrime(int n){
        if(n <= 1) return false;
        for(int i = 2; i * i <= n; i++){
            if(n % i == 0) return false;
        }
        return true;
    }
    public int longestGoodSubsequence(int[] nums) {
        int cnt = 1;
        int n = nums.length;
        int last = 0;
        for(int i = 1; i < n; i++){
            if(isPrime(i - last)){
                last = i;
                cnt++;
            }
        }
        return cnt;
    }
}