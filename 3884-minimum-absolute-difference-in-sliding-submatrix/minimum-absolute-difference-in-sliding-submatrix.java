class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] ans = new int[n - k + 1][m - k + 1];
        for(int i = 0; i <= n - k; i++){
            for(int j = 0; j <= m - k; j++){
                List<Integer> arr = new ArrayList<>();
                for(int a = i; a < i + k; a++){
                    for(int b = j; b < j + k; b++){
                        arr.add(grid[a][b]);
                    }
                }
                Collections.sort(arr);
                int mini = Integer.MAX_VALUE;
                for(int c = 1; c < arr.size(); c++){
                    if (!arr.get(c).equals(arr.get(c - 1))) {
                        mini = Math.min(mini, arr.get(c) - arr.get(c - 1));
                    }
                }
                ans[i][j] = (mini == Integer.MAX_VALUE) ? 0 : mini;;
            }
        }
        return ans;
    }
}