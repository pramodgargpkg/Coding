//problem - https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/
//submission - https://leetcode.com/submissions/detail/650769270/
package Leetcode.BinaryTree;

import java.util.Stack;

public class RecoverATreeFromPreorderTraversal {
    public TreeNode recoverFromPreorder(String traversal) {
        Stack<TreeNode> nodes = new Stack<>();
        TreeNode dummy = new TreeNode(-1);
        int i = 0;
        int val = 0;
        while (i < traversal.length() && traversal.charAt(i) != '-') {
            val = val * 10 + Character.getNumericValue(traversal.charAt(i));
            i++;
        }
        dummy.left = new TreeNode(val);
        nodes.push(dummy.left);
        while (i < traversal.length()) {
            int j = i, height = 0;
            while (j < traversal.length() && traversal.charAt(j) == '-') {
                j++;
                height++;
            }
            val = 0;
            while (j < traversal.length() && traversal.charAt(j) != '-') {
                val = val * 10 + Character.getNumericValue(traversal.charAt(j));
                j++;
            }
            i = j;

            while (height < nodes.size()) {
                nodes.pop();
            }
            TreeNode root = nodes.peek();
            if (root.left == null) {
                root.left = new TreeNode(val);
                nodes.push(root.left);
            } else {
                root.right = new TreeNode(val);
                nodes.push(root.right);
            }
        }
        return dummy.left;
    }
}
