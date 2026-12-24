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
    public TreeNode insertIntoBST(TreeNode root, int val) {

        

        return dfs(root,  val);

    }

    public TreeNode dfs(TreeNode node, int val){

        if(node == null){
            TreeNode next = new TreeNode(val);
            return next;
        }

        if(node.val > val){
            node.left = dfs(node.left, val);
        } else {
            node.right = dfs(node.right, val);
        }

        return node;
    }
}