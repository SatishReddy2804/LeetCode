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
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root,int targetSum) {
        solve(root,targetSum,new ArrayList<>());
        return ans;
    }
    public void solve(TreeNode root,int sum,List<Integer> list) {
        if(root==null) return;
        list.add(root.val);
        sum-=root.val;
        if(root.left==null && root.right==null && sum==0) {
            ans.add(new ArrayList<>(list));
        }
        solve(root.left,sum,list);
        solve(root.right,sum,list);
        list.remove(list.size()-1);
    }
}