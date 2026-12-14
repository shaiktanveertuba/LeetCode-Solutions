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
    private int dominantCount=0;
    public int countDominantNodes(TreeNode root) {
      dominantCount = 0;
        if (root != null) {
            solve(root);
        }
        return dominantCount;
    }

    private int solve(TreeNode node) {
        int currentMax = node.val;

        if (node.left != null) {
            currentMax = Math.max(currentMax, solve(node.left));
        }
        if (node.right != null) {
            currentMax = Math.max(currentMax, solve(node.right));
        }

        if (node.val == currentMax) {
            dominantCount++;
        }

        return currentMax;
    }
}