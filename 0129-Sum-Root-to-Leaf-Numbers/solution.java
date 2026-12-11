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
    public int sumNumbers(TreeNode root) {
        Queue<TreeNode> pathq=new LinkedList<>();
        Queue<Integer> sumq=new LinkedList<>();
        
        pathq.add(root);
        sumq.add(root.val);
        int res=0;

        while(!pathq.isEmpty()){
            int size =pathq.size();
            for(int i=0;i<size;i++){
                TreeNode node=pathq.poll();
                int nodeval=sumq.poll();
                if(node.left==null && node.right==null){
                    res +=nodeval;
                }
                if(node.left !=null){
                    pathq.add(node.left);
                    sumq.add(nodeval*10 + node.left.val);
                }
                if(node.right !=null){
                    pathq.add(node.right);
                    sumq.add(nodeval*10 + node.right.val);
                }
            }
        }
        return res;

    }
}