class Solution {
    public static int firstOccurrence(int[] arr, int n, int x){
        int low = 0;
        int high = n - 1;
        int ans = -1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(arr[mid] == x){
                ans = mid;
                high = mid - 1;
            }
            else if(arr[mid] < x){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans;
    }
    public static int lastOccurrence(int[] arr, int n, int x){
        int low = 0;
        int high = n - 1;
        int ans = -1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(arr[mid] == x){
                ans = mid;
                low = mid + 1;
            }
            else if(arr[mid] > x){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] res = {-1, -1}; 
        int l = nums.length;
        int starind = firstOccurrence(nums, l, target);
        if(starind == -1){
            return res;
        }
        res[0] = starind;
        int lastind = lastOccurrence(nums, l, target);
        res[1] = lastind;
        return res;
    }
}