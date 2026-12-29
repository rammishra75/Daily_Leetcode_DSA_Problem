import java.util.*;

class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {
        // Maps node value -> TreeNode reference so we reuse existing nodes
        HashMap<Integer, TreeNode> map = new HashMap<>();
        // Tracks all nodes that appear as a child
        HashSet<Integer> children = new HashSet<>();

        for (int[] desc : descriptions) {
            int par = desc[0];
            int child = desc[1];
            int isLeft = desc[2];

            // Create the parent or child node only if it doesn't exist yet
            map.putIfAbsent(par, new TreeNode(par));
            map.putIfAbsent(child, new TreeNode(child));

            // Link parent and child
            if (isLeft == 1) {
                map.get(par).left = map.get(child);
            } else {
                map.get(par).right = map.get(child);
            }

            // Record that this node has a parent
            children.add(child);
        }

        // The root is the only node that was never added as a child
        for (int[] desc : descriptions) {
            int par = desc[0];
            if (!children.contains(par)) {
                return map.get(par);
            }
        }

        return null;
    }
}
