package coding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TreeQuestions {

    public static void main(String[] args) {

        //count Number of Paths where the sum equals k (not possibbly root)
        /*TreeNode root1 = buildSampleCountPathsWithSumK();
        int k =8;
        int countPathsWithSumK = countPathsWithSumK(root1, k);
        System.out.println(countPathsWithSumK);*/

        //Return number of root-to-leaf paths where the sum equals a target value K
        /*TreeNode root2 = buildSampleCountPathsWithSumKFromRoot();
        int k =22;
        int countPathsWithSumKFromRoot = countPathsWithSumKFromRoot(root2, k);
        System.out.println(countPathsWithSumKFromRoot);*/

        //Return all root-to-leaf paths where the sum equals a target value K
        /*TreeNode root2 = buildSampleCountPathsWithSumKFromRoot();
        int k =22;
        List<List<Integer>> countPathsWithSumKFromRoot = printAllPathsWithSumKFromRoot(root2, k);
        System.out.println(countPathsWithSumKFromRoot);*/

        //Find the maximum sum of any path in the tree (path can start and end at any node).
        TreeNode root3 = buildMaximumSumFromOneNodeToAnother();
        int maximumSumFromOneNodeToAnother = maximumSumFromOneNodeToAnother(root3);
        System.out.println(maximumSumFromOneNodeToAnother);
    }

    private static int maximumSumFromOneNodeToAnother(TreeNode root) {
        List<List<Integer>> ls = new ArrayList<>();
        int arr[] = new int[1];
        arr[0]= Integer.MIN_VALUE;
        maximumSumFromOneNodeToAnotherDFS(root, arr);
        return arr[0];
    }

    private static int maximumSumFromOneNodeToAnotherDFS(TreeNode root, int res[]) {
        if(root == null) return 0;
        int leftMax = Math.max(0, maximumSumFromOneNodeToAnotherDFS(root.left, res));
        int rightMax = Math.max(0, maximumSumFromOneNodeToAnotherDFS(root.right, res));

        int localMax = root.val+leftMax+rightMax;
        res[0] = Math.max(res[0], localMax);

        return root.val + Math.max(leftMax, rightMax);
    }

    private static List<List<Integer>> printAllPathsWithSumKFromRoot(TreeNode root, int target) {
        List<List<Integer>> ls = new ArrayList<>();
        printAllPathsWithSumKFromRootDFS(root,target, ls, new ArrayList<>());
        return ls;
    }

    private static void printAllPathsWithSumKFromRootDFS(TreeNode root, int target,List<List<Integer>> res, List<Integer> path) {
        if(root == null) return ;
        path.add(root.val);
        if(root.left == null && root.right == null && target-root.val == 0){
            res.add(new ArrayList<>(path));
        }

        printAllPathsWithSumKFromRootDFS(root.left, target-root.val, res, path);
        printAllPathsWithSumKFromRootDFS(root.right, target - root.val, res, path);


        path.remove(path.size()-1);
    }

    private static int countPathsWithSumKFromRoot(TreeNode root, int target) {
        int res = countPathsWithSumKFromRootDFS(root,target, 0);
        return res;
    }

    private static int countPathsWithSumKFromRootDFS(TreeNode root, int target, int currentSum) {
        if(root == null) return 0;
        currentSum += root.val;
        if(root.left == null && root.right == null){
            return target-currentSum ==0?1:0;
        }

        int left =  countPathsWithSumKFromRootDFS(root.left, target, currentSum);
        int right= countPathsWithSumKFromRootDFS(root.right, target, currentSum);

        return left+right;
    }

    private static int countPathsWithSumK(TreeNode root, int target) {
        if(root == null) return 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0,1);
        int k = target;
        int res = countPathsWithSumKDFS(root, 0, hm , target);
        System.out.println(hm);
        return res;
    }

    private static int countPathsWithSumKDFS(TreeNode root, int currentSum, HashMap<Integer, Integer> hm, int target) {
        if(root == null) return 0;

        currentSum += root.val;
        int num_path_till_now = hm.getOrDefault(currentSum - target, 0);

        hm.put(currentSum, hm.getOrDefault(currentSum,0)+1);

        int res = num_path_till_now +
                countPathsWithSumKDFS(root.left,currentSum, hm, target) +
                countPathsWithSumKDFS(root.right,currentSum, hm, target);


        hm.put(currentSum, hm.get(currentSum)-1);

        return res;
    }
    public static TreeNode buildMaximumSumFromOneNodeToAnother() {
        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        return root;
    }

    public static TreeNode buildSampleCountPathsWithSumKFromRoot() {
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(4);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);

        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.left = new TreeNode(5);
        root.right.right.right = new TreeNode(1);

        return root;
    }

    public static TreeNode buildSampleCountPathsWithSumK() {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(-3);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        root.right.right = new TreeNode(11);

        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        root.left.right.right = new TreeNode(1);

        return root;
    }
}
