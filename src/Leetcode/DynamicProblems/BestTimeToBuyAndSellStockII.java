//problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
//submission - https://leetcode.com/submissions/detail/612175306/
package Leetcode.DynamicProblems;

public class BestTimeToBuyAndSellStockII {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i - 1] < prices[i]) {
                maxProfit += prices[i] - prices[i - 1];
            }
        }
        return maxProfit;
    }
}
