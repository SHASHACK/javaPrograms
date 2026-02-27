package Googs.Trees;

public class BSTInsertion {
    Node root;
    public void insert(int val) {
       root = insert(root, val);
    }
    public Node insert(Node root, int val) {
        if(root == null) return new Node(val);

        if(val < root.val) {
            root.left = insert(root.left, val);
        } else if(val > root.val) {
            root.right = insert(root.right, val);
        }
        return root;
    }
}
