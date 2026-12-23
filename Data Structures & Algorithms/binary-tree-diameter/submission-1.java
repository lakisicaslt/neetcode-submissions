class Solution {

    // čvor na steku + zastavica: da li su mu deca već stavljena na stek
    private static class Frame {
        TreeNode node;
        boolean childrenPushed;
        Frame(TreeNode node, boolean childrenPushed) {
            this.node = node;
            this.childrenPushed = childrenPushed;
        }
    }

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Map<TreeNode, Integer> height = new HashMap<>();   // zamena za "return" vrednosti
        Deque<Frame> stack = new ArrayDeque<>();           // zamena za stek poziva
        stack.push(new Frame(root, false));
        int diameter = 0;

        while (!stack.isEmpty()) {
            Frame frame = stack.pop();
            TreeNode node = frame.node;

            if (!frame.childrenPushed) {
                // PRVI dolazak: vrati čvor ispod dece, pa stavi decu iznad njega
                stack.push(new Frame(node, true));
                if (node.right != null) stack.push(new Frame(node.right, false));
                if (node.left != null) stack.push(new Frame(node.left, false));
            } else {
                // DRUGI dolazak: oba deteta su obrađena, pa obradi čvor
                int hL = height.getOrDefault(node.left, 0);    // null dete → 0
                int hR = height.getOrDefault(node.right, 0);

                diameter = Math.max(diameter, hL + hR);        // isto kao: depth = left + right
                height.put(node, 1 + Math.max(hL, hR));        // isto kao: return 1 + max(...)
            }
        }
        return diameter;
    }
}