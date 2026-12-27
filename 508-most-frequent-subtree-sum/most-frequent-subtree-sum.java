/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int findsum(TreeNode root, HashMap<Integer, Integer> mpp){
        if(root == null) return 0;
        int left_sum = findsum(root.left, mpp);
        int right_sum = findsum(root.right, mpp);
        int sum = root.val + left_sum + right_sum;
        mpp.put(sum, mpp.getOrDefault(sum, 0 ) + 1);
        if(mpp.get(sum) > max_freq) max_freq = mpp.get(sum);
        return sum;
    }
    int max_freq = 0;
    public int[] findFrequentTreeSum(TreeNode root) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        findsum(root, mpp);
        List<Integer> ans = new ArrayList<>();
        for(int i : mpp.keySet()){
            if(mpp.get(i) == max_freq){
                ans.add(i);
            }
        }
        int n = ans.size();
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            res[i] = ans.get(i);
        }
        return res;
    }
}