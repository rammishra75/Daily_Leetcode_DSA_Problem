class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;

        // pref[i] = max revenue using normal billboards in range [0..i]
        long[] pref = new long[n];
        for (int i = 0; i < n; i++) {
            long skip = (i > 0) ? pref[i - 1] : 0;
            int prevIdx = findLastLeft(positions, i - 1, (long) positions[i] - gap);
            long take = revenue[i] + (prevIdx >= 0 ? pref[prevIdx] : 0);
            pref[i] = Math.max(skip, take);
        }

        // Case 1: Build no digital billboards at all
        long ans = pref[n - 1];

        // suff[i] = max revenue using normal billboards in range [i..n-1]
        long[] suff = new long[n];
        for (int i = n - 1; i >= 0; i--) {
            long skip = (i + 1 < n) ? suff[i + 1] : 0;
            int nextIdx = findFirstRight(positions, i + 1, (long) positions[i] + gap);
            long take = revenue[i] + (nextIdx < n ? suff[nextIdx] : 0);
            suff[i] = Math.max(skip, take);
        }

        // Case 2: Try placing the single digital billboard at each city i
        for (int i = 0; i < n; i++) {
            long current = (long) revenue[i] * boost;

            // Best normal billboards on the left at distance >= 2 * gap
            int leftIdx = findLastLeft(positions, i - 1, (long) positions[i] - 2L * gap);
            if (leftIdx >= 0) {
                current += pref[leftIdx];
            }

            // Best normal billboards on the right at distance >= 2 * gap
            int rightIdx = findFirstRight(positions, i + 1, (long) positions[i] + 2L * gap);
            if (rightIdx < n) {
                current += suff[rightIdx];
            }

            ans = Math.max(ans, current);
        }

        return ans;
    }

    // Binary search for largest index <= rightBound with positions[idx] <= maxPos
    private int findLastLeft(int[] positions, int rightBound, long maxPos) {
        int left = 0, right = rightBound, ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (positions[mid] <= maxPos) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // Binary search for smallest index >= leftBound with positions[idx] >= minPos
    private int findFirstRight(int[] positions, int leftBound, long minPos) {
        int left = leftBound, right = positions.length - 1, ans = positions.length;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (positions[mid] >= minPos) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}

