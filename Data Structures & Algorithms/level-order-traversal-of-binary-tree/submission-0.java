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
    List<List<Integer>> ls = new ArrayList<>();
    public List<List<Integer>> levelOrder(TreeNode root) {
        dfs(root , 0);       
        return ls;
    }
    private void dfs(TreeNode node , int index){
        if(node == null){
            return;
        }
        if(ls.size() == index){
            ls.add(new ArrayList<>());
        }
        ls.get(index).add(node.val);

        dfs(node.left , index+1);
        dfs(node.right , index+1);
    }
}
