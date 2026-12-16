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
    public TreeNode reverseOddLevels(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        
        int level = 0;
        // ArrayList<List<Integer>> main = new ArrayList<>();
        // main.add(new ArrayList<>(root.val));        

        while(!q.isEmpty()){
        ArrayList<TreeNode> list = new ArrayList<>();
              
              int n = q.size();

              for(int i = 0; i < n; i++){

                TreeNode c = q.poll();
                list.add(c);

                if(c.left != null){
                    q.add(c.left);
                     
                }

                if(c.right != null){
                    q.add(c.right);
                    
                }

              }
             if(level % 2 == 1){
                int l = 0;
                int r = list.size() -  1;

                while(l < r){
                     int temp = list.get(l).val;
                     list.get(l).val = list.get(r).val;
                     list.get(r).val = temp;
                     l++;
                     r--;
                }
               
             }

            
            level++;

        }

        // List<Integer> merge = new ArrayList<>();

        // for(List<Integer> l : main){
        //     merge.addAll(l);
        // }
         
        //  for(int i = 1; i < merge.size() - 1; i++){

        //     temp.left.val = merge.get(i);
        //     temp.right.val = merge.get(i + 1);

           

        //  }
         return root;


         

        
        
    }
}