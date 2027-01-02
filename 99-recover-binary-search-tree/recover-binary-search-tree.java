class Solution {
    TreeNode f;
    TreeNode s;
    TreeNode p;
    public void recoverTree(TreeNode root) {
        inorder(root);
        int t = f.val;
        f.val = s.val;
        s.val = t;
    }
    void inorder(TreeNode r){
        if(r == null) return;
        inorder(r.left);
        if(p != null && p.val > r.val){
            if(f == null) f = p;
            s = r;
        }
        p = r;
        inorder(r.right);
    }
}