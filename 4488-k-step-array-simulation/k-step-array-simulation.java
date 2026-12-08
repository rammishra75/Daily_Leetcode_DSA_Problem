class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] arr = nums.clone();
        int n = nums.length;
        
        for (int j = 0; j < k; j++) {
            int[] updated = arr.clone(); 
            for (int i = 0; i < n; i++) {
              
                if (i > 0 && arr[i] > arr[i - 1]) {
                    updated[i]++;
                }
                if (i < n - 1 && arr[i] <= arr[i + 1]) {
                    updated[i]--;
                }
            }
            arr = updated;
        }
        
        return arr;
    }
}
 