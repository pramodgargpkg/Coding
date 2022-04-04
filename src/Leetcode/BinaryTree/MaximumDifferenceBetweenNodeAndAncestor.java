//problem - https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/
//submission - https://leetcode.com/submissions/detail/649763370/
package Leetcode.BinaryTree;

public class MaximumDifferenceBetweenNodeAndAncestor {
    int ans;

    public int maxAncestorDiff(TreeNode root) {
        ans = 0;
        helper(root, root.val, root.val);
        return ans;
    }

    private void helper(TreeNode root, int maxValue, int minValue) {
        if (root == null) {
            return;
        }
        ans = Math.max(ans, Math.max(Math.abs(maxValue - root.val), Math.abs(minValue - root.val)));
        if (root.val > maxValue) {
            maxValue = root.val;
        }

        if (root.val < minValue) {
            minValue = root.val;
        }

        helper(root.left, maxValue, minValue);
        helper(root.right, maxValue, minValue);
    }
}
