class Solution {
    public int findmax(int[] arr, int ind, int max_or){
        if(ind == arr.length){
            return max_or;
        }
        int take = findmax(arr, ind + 1, arr[ind] | max_or);
        int not_take = findmax(arr, ind + 1, max_or);
        return Math.max(take , not_take);
    }
    public int countMaxOrSubsets(int[] nums) {
        int max_or = 0;
        max_or = findmax(nums, 0, 0);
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