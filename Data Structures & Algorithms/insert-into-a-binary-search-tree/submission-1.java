class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode novi = new TreeNode(val);
        if (root == null) return novi;          // prazno stablo: nov čvor je koren

        TreeNode curr = root;
        while (true) {
            if (val < curr.val) {
                if (curr.left == null) {        // prazno mesto levo: zakači i završi
                    curr.left = novi;
                    break;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {       // prazno mesto desno: zakači i završi
                    curr.right = novi;
                    break;
                }
                curr = curr.right;
            }
        }
        return root;
    }
}