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
    public List<Double> averageOfLevels(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

    List<Double> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int size = queue.size();
            Double levelSum = 0.0;

            for (int i = 0; i < size; i++) {
                TreeNode Node = queue.poll();
                levelSum += Node.val;

                if (Node.left != null) {
                    queue.add(Node.left);
                }
                if (Node.right != null) {
                    queue.add(Node.right);
                }
            }
            // Calculate the average for the current level
            result.add(levelSum / size);
        }

        return result;
    }
}