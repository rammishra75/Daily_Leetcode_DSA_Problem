class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        HashMap<Integer, List<Integer>> mpp = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            mpp.putIfAbsent(nums[i], new ArrayList<>());
            mpp.get(nums[i]).add(i);
        }
        int n = queries.length;
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            if(!mpp.containsKey(x) || mpp.get(x).size() < queries[i]) ans[i] = -1;
            else ans[i] = mpp.get(x).get(queries[i] - 1);
        }
        return ans;
    }
}