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
    private int ans = 0;

    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> cnt = new HashMap<>();

        cnt.put(0L, 1);
        dfs(root, targetSum, 0, cnt);
        return ans;

    }

    private void dfs(TreeNode root, int targetSum, long s, Map<Long, Integer> cnt) {
        if (root == null) {
            return;
        }
        s += root.val;

        ans += cnt.getOrDefault(s - targetSum, 0);

        cnt.put(s, cnt.getOrDefault(s, 0) + 1);
        dfs(root.left, targetSum, s, cnt);
        dfs(root.right, targetSum, s, cnt);
        cnt.put(s, cnt.getOrDefault(s, 0) - 1);

    }
}