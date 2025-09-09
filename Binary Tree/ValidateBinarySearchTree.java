class TreeNode {
         int val;
         TreeNode left;
         TreeNode right;

         TreeNode() {}

         TreeNode(int val) { this.val = val; }
         TreeNode(int val, TreeNode left, TreeNode right) {
             this.val = val;
             this.left = left;
             this.right = right;
         }
     }
public class ValidateBinarySearchTree { // Leetcode 98
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    public boolean isValidBST(TreeNode root, long minVal, long maxVal) {
        if (root == null) { 
            return true;
        }
        if (root.val >= maxVal || root.val <= minVal) {
            return false;
        }

        boolean isLeftValid = isValidBST(root.left, minVal, root.val);
        boolean isRightVaild = isValidBST(root.right, root.val, maxVal);
        return isLeftValid && isRightVaild;
    }
}