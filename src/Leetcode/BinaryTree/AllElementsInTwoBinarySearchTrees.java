//problem - https://leetcode.com/problems/all-elements-in-two-binary-search-trees/
//submission1 - https://leetcode.com/submissions/detail/634522160/
//submission2 - https://leetcode.com/submissions/detail/634536596/
//submission3 - https://leetcode.com/submissions/detail/634541124/
package Leetcode.BinaryTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class AllElementsInTwoBinarySearchTrees {
    List<Integer> list1;
    List<Integer> list2;

    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> sol = new ArrayList<>();
        list1 = new ArrayList<>();
        list2 = new ArrayList<>();
        InorderTraversal(root1, list1);
        InorderTraversal(root2, list2);
        int i = 0, j = 0;
        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                sol.add(list1.get(i));
                i++;
            } else {
                sol.add(list2.get(j));
                j++;
            }
        }
        while (i < list1.size()) {
            sol.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            sol.add(list2.get(j));
            j++;
        }
        return sol;
    }

    private void InorderTraversal(TreeNode root, List<Integer> list) {
        if (root == null)
            return;

        InorderTraversal(root.left, list);
        list.add(root.val);
        InorderTraversal(root.right, list);
    }

    List<Integer> getAllElements2(TreeNode root1, TreeNode root2) {
        List<Integer> sol = new ArrayList<>();
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        while (root1 != null || root2 != null || !stack1.isEmpty() || !stack2.isEmpty()) {
            while (root1 != null) {
                stack1.push(root1);
                root1 = root1.left;
            }

            while (root2 != null) {
                stack2.push(root2);
                root2 = root2.left;
            }
            //submission3
//         if (stack2.isEmpty() || (!stack1.isEmpty() && stack1.peek().val<=stack2.peek().val)){
//             root1 = stack1.pop();
//             sol.add(root1.val);
//             root1 = root1.right;
//         } else {
//             root2 = stack2.pop();
//             sol.add(root2.val);
//             root2 = root2.right;
//         }

            //submission2
            if (!stack1.isEmpty() && !stack2.isEmpty()) {
                if (stack1.peek().val <= stack2.peek().val) {
                    root1 = stack1.pop();
                    sol.add(root1.val);
                    root1 = root1.right;
                } else {
                    root2 = stack2.pop();
                    sol.add(root2.val);
                    root2 = root2.right;
                }
            } else if (!stack2.isEmpty()) {
                root2 = stack2.pop();
                sol.add(root2.val);
                root2 = root2.right;
            } else if (!stack1.isEmpty()) {
                root1 = stack1.pop();
                sol.add(root1.val);
                root1 = root1.right;
            }
        }
        return sol;
    }
}

