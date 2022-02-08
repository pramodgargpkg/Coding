//problem - https://leetcode.com/problems/unique-binary-search-trees/
//submission - https://leetcode.com/submissions/detail/637102018/
package Leetcode.BinaryTree;

public class UniqueBinarySearchTrees {
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
            }
        }
        return dp[n];
    }
}
