//problem - https://leetcode.com/problems/coin-change-2/
//submission1 - https://leetcode.com/submissions/detail/649093941/
//submission2 - https://leetcode.com/submissions/detail/649095201/
package Leetcode.DynamicProblems;

import java.util.Arrays;

public class CoinChange2 {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        if (amount == 0) {
            return 1;
        }
        int[][] dp = new int[coins.length+1][amount+1];
        for (int i=0;i<coins.length+1;i++){
            dp[i][0]=1;
        }
        for (int i=1;i<=amount;i++){
            dp[0][i]=0;
        }

        for (int i=1;i<=coins.length;i++){
            for (int j=1;j<=amount;j++){
                dp[i][j] = dp[i-1][j];
                if (j-coins[i-1]>=0){
                    dp[i][j]+=dp[i][j-coins[i-1]];
                }
            }
        }
        return dp[coins.length][amount];
    }

    public int change2(int amount,int[] coins){
        Arrays.sort(coins);
        if (amount == 0) {
            return 1;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, 0);
        dp[0]=1;
        for (int j = 0; j < coins.length; j++) {
            for (int i = 1; i <= amount; i++) {
                if (i-coins[j]>=0){
                    dp[i]+=dp[i-coins[j]];
                }
            }
        }

        return dp[amount];

    }
}
