//problem - https://leetcode.com/problems/perfect-squares/
//submission - https://leetcode.com/submissions/detail/649785024/
package Leetcode.DynamicProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PerfectSquares {
    public int numSquares(int n) {
        List<Integer> coins = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            coins.add(i * i);
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE - 1);
        dp[0] = 0;
        for (int j = 0; j < coins.size(); j++) {
            for (int i = 1; i <= n; i++) {
                if (i >= coins.get(j) && dp[i - coins.get(j)] != -1) {
                    dp[i] = Math.min(dp[i - coins.get(j)] + 1, dp[i]);
                }
            }
        }
        return dp[n] == Integer.MAX_VALUE - 1 ? -1 : dp[n];

    }
}
