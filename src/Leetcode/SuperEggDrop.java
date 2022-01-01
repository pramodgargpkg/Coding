package Leetcode;

public class SuperEggDrop {
    public int solution(int k, int n) {
        //k-eggs
        //n-floors
        int dp[][] = new int[k + 1][n + 1];

        //for one floor - one trial zero floor zero trial
        for (int i = 1; i <= k; i++) {
            dp[i][1] = 1;
            dp[i][0] = 0;
        }

        //for one egg
        for (int i = 1; i <= n; i++) {
            dp[1][i] = i;
        }

        for (int i = 2; i <= k; i++) {
            for (int j = 2; j <= n; j++) {
                dp[i][j] = Integer.MAX_VALUE;
                for (int x = 1; x <= j; x++) {
                    int res = 1 + Math.max(dp[i - 1][x - 1], dp[i][j - x]);
                    dp[i][j] = Math.min(res, dp[i][j]);
                }
            }
        }

        return dp[k][n];
    }
}
