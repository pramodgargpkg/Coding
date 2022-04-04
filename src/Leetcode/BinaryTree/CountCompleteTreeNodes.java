//problem - https://leetcode.com/problems/count-complete-tree-nodes/
//submission - https://leetcode.com/submissions/detail/650080032/
package Leetcode.BinaryTree;

public class CountCompleteTreeNodes {
    int count;

    public int countNodes(TreeNode root) {
        count = 0;
        inorder(root);
        return count;
    }

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        count++;
        inorder(root.right);
    }
}
