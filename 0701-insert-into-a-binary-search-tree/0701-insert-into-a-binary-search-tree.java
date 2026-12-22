/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null){
            return new TreeNode(val,null,null);
        }
        addNode(root,val);

        return root;
    }

    public void addNode(TreeNode root,int val){
        
        if(val>root.val){
            if(root.right==null){
                root.right=new TreeNode(val,null,null);
            }else{
                addNode(root.right,val);
            }
        }else{
            if(root.left==null){
                root.left=new TreeNode(val,null,null);
            }else{
                addNode(root.left,val);
            }
        }
    }
}