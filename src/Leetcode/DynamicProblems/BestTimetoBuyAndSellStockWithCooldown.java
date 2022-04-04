//problem -https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
//submission -  https://leetcode.com/submissions/detail/649874707/
package Leetcode.DynamicProblems;

public class BestTimetoBuyAndSellStockWithCooldown {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = -10005;
            dp[i][1] = -10005;
        }
        return dfs(dp, prices, 0, 0);
    }

    private int dfs(int[][] dp, int[] prices, int i, int buy) {
        if (i >= prices.length) {
            return 0;
        }
        if (dp[i][buy] != -10005) {
            return dp[i][buy];
        }

        int cooldown = dfs(dp, prices, i + 1, buy);
        if (buy == 0) {
            int temp = dfs(dp, prices, i + 1, 1) - prices[i];
            dp[i][buy] = Math.max(temp, cooldown);
        } else {
            int temp = dfs(dp, prices, i + 2, 0) + prices[i];
            dp[i][buy] = Math.max(temp, cooldown);
        }

        return dp[i][buy];
    }
}
