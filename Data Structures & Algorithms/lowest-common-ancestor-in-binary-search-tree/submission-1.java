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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        TreeNode res;
        if(root.val > p.val && root.val > q.val){
            res = lowestCommonAncestor(root.left, p , q);
        } else if(root.val < p.val && root.val < q.val){
            res = lowestCommonAncestor(root.right, p , q);
        } else{
            return root;
        }

        return res;
        
    }
}
