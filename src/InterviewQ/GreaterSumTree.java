package InterviewQ;

public class GreaterSumTree {
    public static TreeNode bstToGst(TreeNode root) {
        int[] sum = {0}; // Using an array to allow modification in nested calls
        reverseInOrder(root, sum);
        return root;
    }

    private static void reverseInOrder(TreeNode root, int[] sum) {
        if (root != null) {
            reverseInOrder(root.right, sum);
            sum[0] += root.val;
            root.val = sum[0];
            reverseInOrder(root.left, sum);
        }
    }

    public static void main(String[] args) {
        // Example usage
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(1);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);
        root.left.right.right = new TreeNode(3);
        root.right.right.right = new TreeNode(8);

        TreeNode result = bstToGst(root);

        // Print the result (in-order traversal to see the values)
        printInOrder(result);
    }

    private static void printInOrder(TreeNode root) {
        if (root != null) {
            printInOrder(root.left);
            System.out.print(root.val + " ");
            printInOrder(root.right);
        }
    }
}
