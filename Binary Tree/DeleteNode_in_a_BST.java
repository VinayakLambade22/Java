class DeleteNode_in_a_BST { // Leetcode 450
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) {
            return null;
        }
        
        if(key<root.val){                            
            root.left = deleteNode(root.left,key);
            return root;
        }
        
        else if(key>root.val){
            root.right = deleteNode(root.right,key);
            return root;
        }
        
        else{
            if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            else{
                TreeNode temp = root.right;
                temp = inorderSuccessor(temp);
                
                root.val = temp.val;
                root.right = deleteNode(root.right,temp.val);
                return root;
            }
        }
    }

    TreeNode inorderSuccessor(TreeNode temp) {
        while(temp.left!=null){
            temp = temp.left;
        }
        return temp;
    }
}