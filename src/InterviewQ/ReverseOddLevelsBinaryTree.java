package InterviewQ;

public class ReverseOddLevelsBinaryTree {
    static int counter = 0;
    private static TreeNode reverseOddLevels(TreeNode root) {
        preOrder(root);
        return root;
    }
    private static void preOrder(TreeNode root){
        counter++;
        if(root != null) {
            if (counter % 2 != 0) {
                preOrder(root.right);
                preOrder(root.left);
            } else {
                preOrder(root.left);
                preOrder(root.right);
            }
        }
    }
}
