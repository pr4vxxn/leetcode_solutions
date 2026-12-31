import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode #105 - Construct Binary Tree from Preorder and Inorder Traversal (Medium)
 * Link: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 * Topics: Array, Hash Table, Divide and Conquer, Tree, Binary Tree
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
class Solution {
    private int preIdx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) map.put(inorder[i], i);
        return helper(preorder, 0, inorder.length - 1, map);
    }

    private TreeNode helper(int[] pre, int l, int r, Map<Integer, Integer> map) {
        if (l > r) return null;
        int val = pre[preIdx++];
        TreeNode root = new TreeNode(val);
        int mid = map.get(val);
        root.left = helper(pre, l, mid - 1, map);
        root.right = helper(pre, mid + 1, r, map);
        return root;
    }
}
