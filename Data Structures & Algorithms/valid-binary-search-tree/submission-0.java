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
    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;

        return checksubtree(root.left,Long.MIN_VALUE,root.val) && checksubtree(root.right,root.val,Long.MAX_VALUE);
        
    }
    public boolean checksubtree(TreeNode node , long min , long max){
        if(node == null) return true;

        if(node.val <= min|| node.val >=max){
            return false;
        }
        return checksubtree(node.left,min,node.val) && checksubtree(node.right,node.val,max);
    }
}
