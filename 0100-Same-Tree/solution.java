/*Definition for a binary tree node.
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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> ptq=new LinkedList<>();
        Queue<TreeNode> qtq=new LinkedList<>();
        ptq.add(p);
        qtq.add(q);
        while(!ptq.isEmpty() && !qtq.isEmpty()){
            int size =ptq.size();// fetch nodes for two queues
            for(int i=0;i<size;i++){
                TreeNode pnode=ptq.poll();
                TreeNode qnode=qtq.poll();
                if(pnode == null && qnode ==null){
                    continue;
                }
                if(pnode ==null || qnode==null){
                    return false;
                }
                if(pnode.val !=qnode.val){
                    return false;
                }
                ptq.add(pnode.left);
                ptq.add(pnode.right);

                qtq.add(qnode.left);
                qtq.add(qnode.right);
            }
        }
        return true;
    }
}