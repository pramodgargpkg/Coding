//problem - https://leetcode.com/problems/minimum-falling-path-sum/
//submission - https://leetcode.com/submissions/detail/646087197/
package Leetcode.DynamicProblems;

import java.util.Arrays;

public class MinimumFallingPathSum {
    public int minFallingPathSum(int[][] matrix) {
        int r = matrix.length, c = matrix[0].length;
        int[][] dp = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (i == 0) {
                    dp[i][j] = matrix[i][j];
                    continue;
                }
                int temp = Integer.MAX_VALUE;
                if (j - 1 >= 0) temp = Math.min(temp, dp[i - 1][j - 1]);
                temp = Math.min(temp, dp[i - 1][j]);
                if (j + 1 < c) temp = Math.min(temp, dp[i - 1][j + 1]);

                dp[i][j] = matrix[i][j] + temp;
            }
        }
        Arrays.sort(dp[r - 1]);
        return dp[r - 1][0];
    }
}
