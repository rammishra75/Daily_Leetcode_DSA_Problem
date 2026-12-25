class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int max_or = 0;
        for (int num : nums) {
            max_or |= num;
        }
        return find(nums, 0, 0, max_or);
    }
    public int find(int[] arr, int ind, int curr_or, int max_or){
        if(ind == arr.length){
            if(curr_or == max_or) return 1;
            return 0;
        }
        int take = find(arr, ind + 1, curr_or | arr[ind] , max_or);
        int not_take = find(arr, ind + 1, curr_or, max_or);
        return take + not_take;
    }
}