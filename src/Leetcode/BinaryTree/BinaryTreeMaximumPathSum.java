//problem - https://leetcode.com/problems/binary-tree-maximum-path-sum/
//submission - https://leetcode.com/submissions/detail/660502433/
package Leetcode.BinaryTree;

public class BinaryTreeMaximumPathSum {
    int ans;

    public int maxPathSum(TreeNode root) {
        ans = root.val;
        helper(root);
        return ans;
    }

    private int helper(TreeNode root) {
        if (root == null) {
            return -100005;
        }

        int left = helper(root.left);
        int right = helper(root.right);

        ans = Math.max(ans, Math.max(root.val, Math.max(root.val + left + right, root.val + Math.max(left, right))));
        return Math.max(root.val, root.val + Math.max(left, right));
    }
}
