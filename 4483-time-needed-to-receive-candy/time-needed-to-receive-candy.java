class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        int totalChildren = numChildren + 1; // Include Bob at the back of the line

        while (totalChildren > 0) {
            // Default shares for this bag
            int childShare = 8;
            int adultShare = 4;

            // If adults need fewer than 4 candies, give the extras to the children
            if (numAdults < adultShare) {
                childShare += (adultShare - numAdults);
                numAdults = 0;
            } else {
                numAdults -= adultShare;
            }

            // Serve the children's queue (including Bob)
            totalChildren -= childShare;

            // If Bob still hasn't received his candy, wait 5 minutes for the next bag
            if (totalChildren > 0) {
                time += 5;
            }
        }

        return time;
    }
}
