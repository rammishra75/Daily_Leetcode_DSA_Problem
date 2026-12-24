class Solution {
    public double averageWaitingTime(int[][] customers) {
        double waiting_time = 0;
        long busy_time = customers[0][0] + customers[0][1];
        long tot = busy_time - customers[0][0];
        int n = customers.length;
        for(int i = 1; i < n; i++){
            if(busy_time > customers[i][0]){
                tot += busy_time - customers[i][0];
            }
            if(busy_time < customers[i][0]) busy_time = customers[i][0];
            busy_time += customers[i][1];
            tot += customers[i][1];
        }
        waiting_time = (double)tot / n;
        return waiting_time;
    }
}