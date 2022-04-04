//problem - https://leetcode.com/problems/kth-smallest-element-in-a-bst/
//submission1- https://leetcode.com/submissions/detail/648654188/
//submission2 - https://leetcode.com/submissions/detail/648663164/
package Leetcode.BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestElementzInABST {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> tree = new ArrayList<>();
        InorderTraversal(root, tree);
        return tree.get(k - 1);
    }

    private void InorderTraversal(TreeNode root, List<Integer> tree) {
        if (root == null) {
            return;
        }

        InorderTraversal(root.left, tree);
        tree.add(root.val);
        InorderTraversal(root.right, tree);
    }

    private int count;
    private int ans;

    private void helper(TreeNode root, int k) {
        if (root == null) {
            return;
        }

        helper(root.left, k);
        count++;
        if (count == k) {
            ans = root.val;
            return;
        }
        helper(root.right, k);
    }

    public int kthSmallest2(TreeNode root, int k) {
        count = 0;
        ans = 0;
        helper(root, k);
        return ans;
    }
}
