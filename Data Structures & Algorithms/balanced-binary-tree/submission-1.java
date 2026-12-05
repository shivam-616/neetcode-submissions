/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;

    }  
    
public int height(TreeNode root) {
    if (root == null) {
        return 0;
    }

    int left = height(root.left);
    if (left == -1) return -1; // Left subtree is unbalanced

    int right = height(root.right);
    if (right == -1) return -1; // Right subtree is unbalanced

    if (Math.abs(left - right) > 1) {
        return -1; // Current node is unbalanced
    }

    return 1 + Math.max(left, right);
}
}
