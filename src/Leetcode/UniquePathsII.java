//problem - https://leetcode.com/problems/unique-paths-ii/
//submission - https://leetcode.com/submissions/detail/611450195/
package Leetcode;

public class UniquePathsII {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int rows = obstacleGrid.length, columns = obstacleGrid[0].length;
        int[][] dp = new int[rows][columns];

        if (obstacleGrid[rows - 1][columns - 1] == 1) {
            return 0;
        }
        dp[rows - 1][columns - 1] = 1;

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = columns - 1; j >= 0; j--) {
                if (i == rows - 1 && j == columns - 1) {
                    continue;
                } else if (i == rows - 1) {
                    if (obstacleGrid[i][j] == 1) {
                        dp[i][j] = 0;
                    } else dp[i][j] = dp[i][j + 1];
                } else if (j == columns - 1) {
                    if (obstacleGrid[i][j] == 1) {
                        dp[i][j] = 0;
                    } else dp[i][j] = dp[i + 1][j];
                } else {
                    if (obstacleGrid[i][j] == 1) {
                        dp[i][j] = 0;
                    } else {
                        dp[i][j] = dp[i + 1][j] + dp[i][j + 1];
                    }
                }
            }
        }
        return dp[0][0];
    }

}
