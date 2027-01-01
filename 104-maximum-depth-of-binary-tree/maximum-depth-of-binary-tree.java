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
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int[] max=new int[1];
        helper(root,1,max);
        return max[0];
        
    }
    void helper(TreeNode root,int l,int[] max){
        if(root==null){
            return;
        }
        max[0]=Math.max(max[0],l);
        helper(root.left,l+1,max);
        
        helper(root.right,l+1,max);

    }
}