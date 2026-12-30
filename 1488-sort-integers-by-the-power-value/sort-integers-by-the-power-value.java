class Solution {
    public int getKth(int lo, int hi, int k) {
        TreeMap<Integer, List<Integer>> mpp = new TreeMap<>();
        for(int i = lo; i <= hi; i++){
            int num = i;
            int steps = 0;
            while(num != 1){
                steps++;
                if(num % 2 == 0) num = num / 2;
                else num = 3 * num + 1;
            }
            mpp.putIfAbsent(steps, new ArrayList<>());
            mpp.get(steps).add(i);
        }
        int a = 0;
        for(int i : mpp.keySet()){
            List<Integer> temp = mpp.get(i);
            Collections.sort(temp);
            for(int x : temp){
                a++;
                if(a == k) return x;
                
            }
        }
        return 0;
    }
}