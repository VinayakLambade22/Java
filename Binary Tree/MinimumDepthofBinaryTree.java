class MinimumDepthofBinaryTree { // Leetcode 111
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    
        TreeNode(int x) {
            val = x;
        }
    }
    
    static int mi=Integer.MAX_VALUE;
    static void rec( TreeNode curr, int level) {
        if( curr== null) {
            return;
        }
        if( curr.left==null && curr.right==null ) {
            // leaf node
            if( level< mi ) {
                mi= level;
            }
            return ;
        } 
         
        rec( curr.left, level+1);
        rec( curr.right, level+1);
    }
    public int minDepth(TreeNode root) {
        if( root==null ){
            return 0;
        }
        mi= Integer.MAX_VALUE;
        rec(  root , 1 );
        return mi;
    }
    public static void main(String[] args) {
         // Creating a binary tree for testing
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
    
        // Creating an object of MinimumDepthofBinaryTree and calling the method
        MinimumDepthofBinaryTree solution = new MinimumDepthofBinaryTree();
        int result = solution.minDepth(root);
        System.out.println("Minimum Depth: " + result);
    }
}
