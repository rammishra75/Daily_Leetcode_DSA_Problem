class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(int i = 0; i < n; i++){
            mpp.put(nums[i], i);
        }
        for(int[] a: operations){
            int val = a[0];
            if(mpp.containsKey(val)){
                int ind = mpp.get(val);
                mpp.remove(val);
                mpp.put(a[1], ind);
                nums[ind] = a[1];
            }
            
        }
        return nums;
    }
}