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
    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> leftq=new LinkedList<>();
         Queue<TreeNode> rightq=new LinkedList<>();

        leftq.add(root.left);
        rightq.add(root.right);

        while (!leftq.isEmpty() && !rightq.isEmpty()) {
            int size=leftq.size();
            for(int i=0;i<size;i++) // used to check level wise
            {
            TreeNode leftnode = leftq.poll();
            TreeNode rightnode = rightq.poll();

            // If both nodes are null, this path is symmetric
            if (leftnode == null && rightnode == null) {
                continue;
            }

            // If only one node is null, or values don't match, it is asymmetric
            if (leftnode == null || rightnode == null) {
                return false;
            }
            if (leftnode.val != rightnode.val) {
                return false;                   
            } 
            // Push left child of P to right child of Q
            leftq.add(leftnode.left);
            leftq.add(leftnode.right);

            // Push right child of P to left child of Q
            rightq.add(rightnode.right);    
            rightq.add(rightnode.left);
            }
        }
        return true;
    }
}