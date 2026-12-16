class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans = new int[n];
        for(int[] a: bookings){
            for(int i = a[0] - 1; i < a[1]; i++){
                ans[i] += a[2];
            }
        }
        return ans;
    }
}