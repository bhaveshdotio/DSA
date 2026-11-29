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
    private int answer;
    public void maxdepthhelper(TreeNode node,int depth){
        if(node==null){
            return;
        }
        answer=Math.max(answer,depth);
        maxdepthhelper(node.left,depth+1);
        maxdepthhelper(node.right,depth+1);
    }
    public int maxDepth(TreeNode root) {
        if(root==null){
            return answer;
        }
        maxdepthhelper(root,1);
        return answer;
    }
}