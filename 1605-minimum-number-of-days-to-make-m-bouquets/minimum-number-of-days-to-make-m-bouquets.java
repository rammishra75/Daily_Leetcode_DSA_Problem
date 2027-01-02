class Solution {
    public static boolean ispossible(int[] arr, int days, int m, int k){
        int totboqut = 0;
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= days){
                count++;
            }else{
                totboqut += count / k;
                count = 0;
            }
        }
        totboqut += count / k;
        if(totboqut >= m){
            return true;
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int l = bloomDay.length;
        if(l < (long)m * k){
            return -1;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for(int i = 0; i < l; i++){
            if(bloomDay[i] < low){
                low = bloomDay[i];
            }
            if(bloomDay[i] > high){
                high = bloomDay[i];
            }
        }
        while(low <= high){
            int mid = (low + high) / 2;
            if(ispossible(bloomDay, mid, m , k)){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
}