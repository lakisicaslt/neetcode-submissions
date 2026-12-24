class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;                        // ključ ne postoji
        }

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            // našli smo čvor za brisanje
            if (root.left == null) return root.right;   // 0 dece ili samo desno dete
            if (root.right == null) return root.left;   // samo levo dete

            // dvoje dece: nađi najmanji čvor u desnom podstablu (naslednika)
            TreeNode succ = root.right;
            while (succ.left != null) {
                succ = succ.left;
            }

            root.val = succ.val;                                // upiši naslednika na mesto obrisanog
            root.right = deleteNode(root.right, succ.val);      // obriši naslednika iz desnog podstabla
        }

        return root;
    }
}