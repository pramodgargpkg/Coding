package Leetcode.DynamicProblems;

public class BestTimeToBuyAndSellStockIV {
    public int maxProfit(int k, int[] prices) {
        int[][] dp = new int[prices.length][2];
        for (int i = 0; i < prices.length; i++) {
            dp[i][0] = -10005;
            dp[i][1] = -10005;
        }

        return dfs(dp, prices, k, k, 0, 0);
    }

    private int dfs(int[][] dp, int[] prices, int buyCount, int sellCount, int i, int buy) {
//        if (i >= prices.length) {
//            return 0;
//        }
//
//        if (dp[i][buy] != -10005) {
//            return dp[i][buy];
//        }
//        int cooldown = dfs(dp, prices, k, i + 1, buy);
//        if (buy == 0 && k>0) {
//            int temp = dfs(dp, prices, k - 1, i + 1, 1) - prices[i];
//            dp[i][buy] = Math.max(cooldown, temp);
//        } else if (k >= 0 && buy == 1) {
//            int temp = dfs(dp, prices, k, i + 1, 0) + prices[i];
//            dp[i][buy] = Math.max(cooldown, temp);
//        }
//
//        return dp[i][buy];

        if (i >= prices.length) {
            return 0;
        }

        if (dp[i][buy] != -10005) {
            return dp[i][buy];
        }
        int cooldown = dfs(dp, prices, buyCount, sellCount, i + 1, buy);
        if (buy == 0 && buyCount == sellCount && buyCount > 0) {
            int temp = dfs(dp, prices, buyCount - 1, sellCount, i + 1, 1) - prices[i];
            dp[i][buy] = Math.max(cooldown, temp);
        } else if (buy == 1 && buyCount + 1 == sellCount) {
            int temp = dfs(dp, prices, buyCount, sellCount-1, i + 1, 0) + prices[i];
            dp[i][buy] = Math.max(cooldown, temp);
        }

        return dp[i][buy];
    }
}
