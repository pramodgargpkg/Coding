//problem - https://leetcode.com/submissions/detail/647423069/
//submission - https://leetcode.com/submissions/detail/647423069/
package Leetcode.DynamicProblems;

import java.util.Arrays;

public class LongestPalindromicSubsequence {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return util(0, s.length()-1, s, dp);
    }

    private int util(int i, int j, String s, int[][] dp) {
        if (i < 0 || j >= s.length() || i>j)
            return 0;
        if (i == j) {
            dp[i][j] = 1;
            return dp[i][j];
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (s.charAt(i) == s.charAt(j)) {
            return dp[i][j] = 2 + util(i + 1, j - 1, s, dp);
        } else {
            return dp[i][j] = Math.max(util(i + 1, j, s, dp), util(i, j - 1, s, dp));
        }
    }

}
