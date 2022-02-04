//problem - https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/
//submission - https://leetcode.com/submissions/detail/634567333/

package Leetcode.BinaryTree;

public class MaximumProductOfSplittedBinaryTree {
    long total_sum = 0;
    long maxProductAns = Integer.MIN_VALUE;

    public int maxProduct(TreeNode root) {
        total_sum = totalSum(root);
        maxProductUtil(root);
        return (int) (maxProductAns % 1_00_00_00_00_7);
    }

    private long maxProductUtil(TreeNode root) {
        if (root == null) {
            return 0;
        }
        long leftSum = maxProductUtil(root.left);
        long rightSum = maxProductUtil(root.right);
        long currSum = leftSum + rightSum + root.val;
        maxProductAns = Math.max(maxProductAns, ((total_sum - currSum) * currSum));
        return currSum;
    }

    private long totalSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return totalSum(root.left) + totalSum(root.right) + root.val;
    }
}
