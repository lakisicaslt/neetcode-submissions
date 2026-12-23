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

    private boolean res = true;
    public boolean isBalanced(TreeNode root) {

        dfs(root);

        return res;
        
    }

    public int dfs(TreeNode node){

        if(node == null) return 0;

        int left = dfs(node.left);
        int right = dfs(node.right);

        if(left == 0 && right == 0){
            return 1;
        }else{
            if(Math.abs(left - right)>1){
                this.res = false;
            }
            return Math.max(left, right)+1;
        }

    }
}
