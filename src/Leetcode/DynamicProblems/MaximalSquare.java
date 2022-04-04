//problem - https://leetcode.com/problems/maximal-square/
//submission - https://leetcode.com/submissions/detail/646958800/
package Leetcode.DynamicProblems;

public class MaximalSquare {
    public int maximalSquare(char[][] matrix) {
        int dp[][] = new int[matrix.length][matrix[0].length];
        int ans = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == '0') {
                    dp[i][j] = 0;
                    continue;
                }

                int temp = 305;
                if (i - 1 >= 0 && j - 1 >= 0) {
                    temp = Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
                if (temp == 305) {
                    temp = 0;
                }
                temp++;
                ans = Math.max(ans, temp);
                dp[i][j] = temp;
            }
        }

        return ans*ans;
    }
}
