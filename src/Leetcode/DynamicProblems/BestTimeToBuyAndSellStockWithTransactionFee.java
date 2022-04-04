//problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
//submission - https://leetcode.com/submissions/detail/649878417/
package Leetcode.DynamicProblems;

public class BestTimeToBuyAndSellStockWithTransactionFee {
    public int maxProfit(int[] prices, int fee) {
        int[][] dp = new int[prices.length][2];
        for (int i = 0; i < prices.length; i++) {
            dp[i][0] = -10005;
            dp[i][1] = -10005;
        }
        return dfs(dp, prices, fee, 0, 0);
    }

    private int dfs(int[][] dp, int[] prices, int fee, int i, int buy) {
        if (i >= prices.length) {
            return 0;
        }

        if (dp[i][buy] != -10005) {
            return dp[i][buy];
        }
        int cooldown = dfs(dp, prices, fee, i, buy);
        if (buy == 0) {
            int temp = dfs(dp, prices, fee, i + 1, 1) - prices[i];
            dp[i][buy] = Math.max(cooldown, temp);
        } else {
            int temp = dfs(dp, prices, fee, i + 1, 0) + prices[i] - fee;
            dp[i][buy] = Math.max(cooldown, temp);
        }

        return dp[i][buy];
    }

}
