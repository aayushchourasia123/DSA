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
    //tc=O(n)
    public boolean isBalanced(TreeNode root) {
        return dfs(root)!=-1;
    }
    public int dfs(TreeNode root){
        if(root==null) return 0;
        int leftH=dfs(root.left);
        int rightH=dfs(root.right);
        if(leftH==-1 || rightH==-1) return -1;
        if(Math.abs(leftH-rightH)>1) return -1;
        return Math.max(leftH,rightH)+1;
    }
}