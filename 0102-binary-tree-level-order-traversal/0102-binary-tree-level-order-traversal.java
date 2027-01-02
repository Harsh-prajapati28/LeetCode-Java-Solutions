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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> q1=new LinkedList<>();
        Queue<TreeNode> q2=new LinkedList<>();
        q1.offer(root);
        while(!q1.isEmpty()){
            List<Integer> list=new ArrayList<>();
            while(!q1.isEmpty()){
                TreeNode front=q1.poll();
                if(front.left!=null){
                    q2.offer(front.left);
                }
                if(front.right!=null){
                    q2.offer(front.right);
                }
                list.add(front.val);
            }
            ans.add(list);
            Queue<TreeNode> temp=q1;
            q1=q2;
            q2=temp;
        }
        return ans;

    }
}