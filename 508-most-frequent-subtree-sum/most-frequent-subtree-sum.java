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
    private int maxFreq = 0;
    private List<Integer> ans = new ArrayList<>();
    private Map<Integer, Integer> freqMap = new HashMap<>();

    public int[] findFrequentTreeSum(TreeNode root) {
        findSum(root);
        
        int[] res = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            res[i] = ans.get(i);
        }
        return res;
    }

    private int findSum(TreeNode root) {
        if (root == null) return 0;

        int sum = root.val + findSum(root.left) + findSum(root.right);
        
        // Update frequency once and store in a local variable
        int count = freqMap.getOrDefault(sum, 0) + 1;
        freqMap.put(sum, count);

        // Update result list immediately to avoid a second pass over the map
        if (count > maxFreq) {
            maxFreq = count;
            ans.clear();
            ans.add(sum);
        } else if (count == maxFreq) {
            ans.add(sum);
        }

        return sum;
    }
}
