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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        if(root  == null){
            return ans;
        }
        qu.add(root);
        while(!(qu.isEmpty())){
            TreeNode temp = null;
            int size = qu.size();
            for(int i = 0 ; i<size;i++){
                temp = qu.remove();
                if(temp.left != null)  qu.add(temp.left);
                if(temp.right != null) qu.add(temp.right);
            }
            System.out.println(temp.val);
            ans.add(temp.val);
        }
        return ans;
    }
}
