class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        List<List<Integer>> ans = new ArrayList<>();
        HashMap<Integer, int[]> mpp = new HashMap<>();
        for(int[] a : matches){
            int win = a[0];
            int loss = a[1];
            if(!mpp.containsKey(win)){
                mpp.put(win, new int[]{0, 0});
            }
            if(!mpp.containsKey(loss)){
                mpp.put(loss, new int[]{0, 0});
            }
            mpp.get(win)[0]++;
            mpp.get(loss)[1]++;
        }
        List<Integer> winners = new ArrayList<>();
        List<Integer> losers = new ArrayList<>();
        for(Integer a : mpp.keySet()){
            if(mpp.get(a)[1] == 0) winners.add(a);
            if(mpp.get(a)[1] == 1) losers.add(a);
        }
        Collections.sort(winners);
        Collections.sort(losers);
        ans.add(winners);
        ans.add(losers);
        return ans;
    }
}