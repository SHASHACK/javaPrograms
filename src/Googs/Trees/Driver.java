package Googs.Trees;

import java.util.List;

public class Driver {

    public static void main(String[] args) {

        BSTInsertion bst = new BSTInsertion();
        Traversal traversal = new Traversal();

        int[] values = {5, 3, 7, 2, 4, 6, 8};

        for (int v : values) {
            bst.insert(v);
        }

        System.out.println("BST Structure:");
        printTree(bst.root);

        System.out.println("Preorder Traversal:");
        traversal.preorder(bst.root);
        System.out.println();

        System.out.println("Inorder Traversal:");
        traversal.inorder(bst.root);
        System.out.println();

        System.out.println("Postorder Traversal:");
        traversal.postOrder(bst.root);
        System.out.println();

        System.out.println("Level Order Traversal:");
        List<List<Integer>> levels = traversal.levelOrder(bst.root);
        System.out.println(levels);
    }

    private static void printTree(Node root) {
        printTree(root, 0);
    }

    private static void printTree(Node root, int level) {
        if (root == null) return;

        printTree(root.right, level + 1);

        for (int i = 0; i < level; i++) {
            System.out.print("    "); // 4 spaces per level
        }
        System.out.println(root.val);

        printTree(root.left, level + 1);
    }
}