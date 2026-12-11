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
    public List<Integer> rightSideView(TreeNode root) {
         Queue<TreeNode> que=new LinkedList<>();
        List<Integer> res=new ArrayList<>();
        if (root == null) { // check the root present are not before adding 
            return res;
        }
        que.add(root); // error: appending int to treenode one --> if we write(root.val)
        while(!que.isEmpty()){
            int n = que.size();
           // List<Integer> level=new ArrayList<>();
           TreeNode node=null;
            for(int i=0 ; i<n; i++){
                node=que.poll();
                //level.add(node.val);  // add node value in array
                if(node.left!=null){ // indicates node on left
                    que.add(node.left);
                }
                if(node.right!=null){ // indicates node on left
                    que.add(node.right);
                }
            }
            // level--> inner list
            // travsed nodes which are present in the list 
            // res --> outermost list
            res.add(node.val);
        }
        return res;
    }
}