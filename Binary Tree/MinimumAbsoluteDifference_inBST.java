
class MinimumAbsoluteDifference_inBST { // Leetcode 530
    int ans = Integer.MAX_VALUE;
    int prev = -1;
    
    public int getMinimumDifference(TreeNode root) {
        if (root == null) return ans;
        
        getMinimumDifference(root.left);
        
        if (prev != -1) {
            ans = Math.min(ans, root.val - prev);
        }
        prev = root.val;
        
        getMinimumDifference(root.right);
        
        return ans;
    }
}