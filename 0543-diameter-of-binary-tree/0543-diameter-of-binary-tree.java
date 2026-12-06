class Solution {

    int dia = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        height(root);

        return dia;
    }

    public int height(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);

        // Current node diameter
        dia = Math.max(dia, lh + rh);

        return Math.max(lh, rh) + 1;
    }
}