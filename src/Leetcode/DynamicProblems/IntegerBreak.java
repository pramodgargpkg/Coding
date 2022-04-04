package Leetcode.DynamicProblems;

import java.util.Arrays;

public class IntegerBreak {
    public int integerBreak(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,0);
        dp[2]=1;
        for (int i = 2; i < n + 1; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max(dp[i], Math.max(dp[i - j], i - j) * Math.max(dp[j], j));
            }
        }
        return dp[n];
    }
}
