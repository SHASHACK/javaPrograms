package coding;

import java.util.ArrayList;
import java.util.List;

import static coding.FormTree.buildBST;

public class FindLeaves {
    static List<List<Integer>> ans = new ArrayList<>();
    public static void main(String[] args) {
        int[] inorder = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        TreeNode root = buildBST(inorder, 0, inorder.length - 1);
//        System.out.println("Inorder Traversal of Constructed BST:");
//        inorderTraversal(root);

        dfs(root);
        System.out.println(ans);
    }

    public static int dfs(TreeNode u) {
        if (u == null) {
            return -1;
        }
        int leftLevel = dfs(u.left);
        int rightLevel = dfs(u.right);
        int currentLevel = Math.max(leftLevel, rightLevel)
                + 1; // calculate level of current node
        while (ans.size()
                <= currentLevel) { // create more space in ans if necessary
            ans.add(new ArrayList<Integer>());
        }
        ans.get(currentLevel).add(u.val);
        return currentLevel;
    }

}
