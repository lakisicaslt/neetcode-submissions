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
    public int maxDepth(TreeNode root) {

        dfs(root, 1);
        return maxDepth;

        
    }

    private void dfs(TreeNode node, int i){
        if(node == null) return;

        maxDepth = Math.max(maxDepth, i);

        dfs(node.left, i + 1);
        dfs(node.right, i + 1);
    }
}
