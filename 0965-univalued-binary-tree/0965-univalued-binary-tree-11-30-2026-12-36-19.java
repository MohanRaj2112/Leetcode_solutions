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
      public boolean dfs(TreeNode root , int check){
        if(root == null){
            return true;
        } 

        if((root.val > check) || (root.val < check)){
            return false;
            
        }
        

        return dfs(root.left , check) && dfs(root.right ,  check);

      }

    public boolean isUnivalTree(TreeNode root) {
        boolean val = true;
        int check = root.val;
        
        
        return dfs(root , check);
       
        
    }
}