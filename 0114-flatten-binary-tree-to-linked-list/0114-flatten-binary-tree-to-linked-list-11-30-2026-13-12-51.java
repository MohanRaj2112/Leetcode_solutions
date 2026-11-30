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

     Queue<TreeNode> q = new LinkedList<>();
     
     public void PreOrder(TreeNode root)
     {
        if(root == null){
            return;
        }
        

        q.add(root);

          PreOrder(root.left);
          PreOrder(root.right);
            
     }
   
    public void flatten(TreeNode root) {

        // q.clear();

        PreOrder(root);

        TreeNode temp = null;

        while(!q.isEmpty()){
              TreeNode c = q.poll();

              if(temp != null){
                 temp.left = null;
                 temp.right = c;

              }

              temp = c;

        }

        // if(temp != null){
        //     temp.left = null;
        //     temp.right = null;
        // }




     }
    }
    
