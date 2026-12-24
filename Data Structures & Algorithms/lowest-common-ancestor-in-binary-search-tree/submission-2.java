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
    TreeNode curr = root;
    while (curr != null) {
        if (p.val < curr.val && q.val < curr.val) {
            curr = curr.left;          // oba levo
        } else if (p.val > curr.val && q.val > curr.val) {
            curr = curr.right;         // oba desno
        } else {
            return curr;               // razdvojeni, ili je jedan od njih baš curr
        }
    }
    return null;                       // ne dešava se, jer zadatak garantuje da p i q postoje
}
}
