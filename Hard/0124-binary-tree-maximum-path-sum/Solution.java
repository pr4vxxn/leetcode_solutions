/**
 * LeetCode #124 - Binary Tree Maximum Path Sum (Hard)
 * Link: https://leetcode.com/problems/binary-tree-maximum-path-sum/
 * Topics: Dynamic Programming, Tree, Depth-First Search, Binary Tree
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h), where h is tree height
 */
class Solution {
    private int best = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        gain(root);
        return best;
    }

    private int gain(TreeNode node) {
        if (node == null) return 0;
        int l = Math.max(0, gain(node.left));
        int r = Math.max(0, gain(node.right));
        best = Math.max(best, node.val + l + r);
        return node.val + Math.max(l, r);
    }
}
