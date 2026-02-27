package coding;

public class FormTree {

    public static TreeNode buildBST(int[] inorder, int start, int end) {
        if (start > end) return null;

        int mid = (start + end) / 2;

        TreeNode root = new TreeNode(inorder[mid]);

        root.left = buildBST(inorder, start, mid - 1);
        root.right = buildBST(inorder, mid + 1, end);

        return root;
    }

    public static void inorderTraversal(TreeNode root) {
        if (root == null) return;
        inorderTraversal(root.left);
        System.out.print(root.val + " ");
        inorderTraversal(root.right);
    }
}
