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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        boolean res = dfs(root, subRoot);

        return res;
    }

    public boolean dfs(TreeNode node, TreeNode subRoot){
        if(node == null) return false;

        boolean isSub = false;

        if(node.val == subRoot.val){
            isSub = isSameTree(node, subRoot);
        }

        boolean left = dfs(node.left, subRoot);
        boolean right= dfs(node.right, subRoot);

        if(left || right || isSub){
            return true;
        } else{
            return false;
        }
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        return p.val == q.val
            && isSameTree(p.left, q.left)
            && isSameTree(p.right, q.right);
    }
}
