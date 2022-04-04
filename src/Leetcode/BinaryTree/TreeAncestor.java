package Leetcode.BinaryTree;

import java.util.List;

public class TreeAncestor {
    List<List<Integer>> ancestors;

//    public TreeAncestor(int n, int[] parent) {
//        ancestors = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//            ancestors.add(new ArrayList<>());
//        }
//        ancestors.get(0).add(-1);
//        for (int i = 1; i < parent.length; i++) {
//            List<Integer> nodes = ancestors.get(parent[i]);
//            ancestors.get(i).add(parent[i]);
//            ancestors.get(i).addAll(nodes);
//        }
//    }

    public int getKthAncestor(int node, int k) {
        int r = 0;
        while (k > 0) {
            if ((k & 1) == 1) node = dp[r][node];
            if (node == -1) break;
            r++;
            k >>= 1;
        }
        return node;
    }

    int dp[][];
    int maxHeight;

    public TreeAncestor(int n, int[] parent) {
        maxHeight = (int) (Math.log(n) / Math.log(2)) + 1;
        dp = new int[maxHeight][n];
        dp[0] = parent;

        for (int i = 1; i < maxHeight; i++) {
            for (int j = 0; j < n; j++) {
                int last = dp[i - 1][j];
                dp[i][j] = last == -1 ? last : dp[i - 1][last];
            }
        }
    }
}
