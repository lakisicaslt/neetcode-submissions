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

    private int maxDepth = 0;
    public int diameterOfBinaryTree(TreeNode root) {

        dfs(root);

        return maxDepth;
        
    }

    private int dfs(TreeNode node){
        if(node == null){
            return 0;
        }

        int left = dfs(node.left);
        int right = dfs(node.right);

        int depth = left + right;
        if(depth > maxDepth){
            maxDepth = depth;
        }

        if(left == 0 && right == 0){
            return 1;
        }else{
            return Math.max(left, right) + 1;
        }
    }
}
