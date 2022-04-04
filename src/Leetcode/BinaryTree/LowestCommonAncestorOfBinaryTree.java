//problem- https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
//submission - https://leetcode.com/submissions/detail/648640935/
package Leetcode.BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class LowestCommonAncestorOfBinaryTree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p == q) {
            return p;
        }
        List<TreeNode> path1 = new ArrayList<>();
        List<TreeNode> path2 = new ArrayList<>();
        hasPath(root, p, path1);
        hasPath(root, q, path2);
        int i=0;
        for (i = 0; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                return path1.get(i - 1);
            }
        }
        if (i<path1.size()){
            return path1.get(i-1);
        }

        if (i<path2.size()){
            return path2.get(i-1);
        }
        return path1.get(0);
    }

    private boolean hasPath(TreeNode root, TreeNode p, List<TreeNode> path) {
        if (root == null) {
            return false;
        }

        path.add(root);
        if (root == p) {
            return true;
        }
        if (hasPath(root.left, p, path) || hasPath(root.right, p, path)) {
            return true;
        }

        path.remove(root);
        return false;
    }

    public TreeNode lowestCommonAncestor2(TreeNode root, TreeNode a, TreeNode b) {
        if(root == null){
            return null;
        }
        if(root == a || root == b){
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, a, b);
        TreeNode right = lowestCommonAncestor(root.right, a, b);
        if(left == null && right == null){
            return null;
        }
        if(left!=null && right != null){
            return root;
        }
        if(left == null){
            return right;
        }
        else{
            return left;
        }
    }
}
