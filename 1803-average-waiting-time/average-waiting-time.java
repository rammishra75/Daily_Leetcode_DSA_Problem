class Solution {
    public double averageWaitingTime(int[][] customers) {
        long tot = 0;
        int busy_time = 0;
        int n = customers.length;

        for (int i = 0; i < n; i++) {
            int arrival = customers[i][0];
            int prepTime = customers[i][1];

            // Chef starts when both the chef is free and the customer has arrived
            busy_time = Math.max(busy_time, arrival) + prepTime;
            
            // Total wait = finish time - arrival time
            tot += (busy_time - arrival);
        }

        return (double) tot / n;
    }
}
