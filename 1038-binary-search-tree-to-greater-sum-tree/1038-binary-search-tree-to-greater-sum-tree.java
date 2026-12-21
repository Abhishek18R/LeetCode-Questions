
class Solution {
    int sum = 0;

    public TreeNode bstToGst(TreeNode root) {
        if (root == null) {
            return null;
        }

        // Right subtree
        bstToGst(root.right);

        // Update current node
        sum += root.val;
        root.val = sum;

        // Left subtree
        bstToGst(root.left);

        return root;
    }
}
